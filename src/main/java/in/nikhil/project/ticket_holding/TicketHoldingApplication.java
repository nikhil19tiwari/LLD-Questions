package in.nikhil.project.ticket_holding;
/**
 * /**
1->i have to first understand the problem like what we are going to design
2-> make some assumption what we have to to do make clarity
3-> define the functional requirement
4-> then non-functional
5-> write the entities
6-> draw the UML
7-> implement first version
8-> the upgrade
1. Ticket Hold System (flash sale)
Users select seats and get a 5-minute hold. They must pay before it expires, otherwise the seats are released to others. 10,000 users may fight for 100 seats.
Think about: hold vs sold states, expiry without a thread per hold, two users grabbing the same seat.

rough flow -> there is 100 seats and multiple user came and try to allocate the seat only few are able to get each seat alloation, 5 min to hold this process,between 
this time user has to pay otherwise next user got the seat
assumption-> 
functional-requirement:
what is the next user ticket allocation strategy
how we check which user are able to get ticket
Types of seat we are going to have
what is the payment strategy
Non-Functional Requirement:
design should be scalable
time & space complexity should be optimized
design should be thread safe
entities:
User,Seat,SeatType,HoldingController,Payment,HoldingState
Enum SeatType:Regular,Silver,Gold,Platinum,
Seat:id,SeatType,isAvaliable,color,size, etc..
User:id,name,Gender,phone etc..
HoldingState:QUEUED,PENDING,CANCEL,COMPLETE
*/
public class TicketHoldingApplication {
	public static void main(String []args) {
		
	}
}
