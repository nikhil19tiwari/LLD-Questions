package in.nikhil.project.ticket_holding;

public enum HoldingState {
    QUEUED{
    	@Override
    	public HoldingState nextState() {
    		return PENDING;
    	}
    },
    PENDING{
    	@Override
    	public HoldingState nextState() {
    		return COMPLETE;
    	}
    }
    ,COMPLETE{
    	@Override
    	public HoldingState nextState() {
    		return COMPLETE;
    	}
    }
    ,CANCEL{
    	@Override
    	public HoldingState nextState() {
    		return CANCEL;
    	}
    };
	public abstract HoldingState nextState(); 
}


