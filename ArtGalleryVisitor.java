/**
 * This is the Abstract class for Art Gallery Visitors
 * @Author Ashray Bastola
 * 2025-08
 */
// This is the parent class for all visitors - contains shared data and methods
public abstract class ArtGalleryVisitor {
    protected int visitorId;
    protected String fullName;
    protected String gender;
    protected String contactNumber;
    protected String registrationDate;
    protected double ticketCost;
    protected String ticketType;
    protected int visitCount;
    protected double rewardPoints;
    protected final int cancelLimit;
    protected int cancelCount;
    protected String cancellationReason;
    protected double refundableAmount;
    protected boolean isActive;
    protected boolean isBought;
    protected int buyCount;
    protected double finalPrice;
    protected double discountAmount;
    protected String artworkName;
    protected double artworkPrice;
    
    /**
     * Creates a new visitor with the provided personal and ticket details.
     * <p>
     * Sets counts and monetary fields to zero defaults, marks the account as
     * inactive and not bought, sets cancellation limit to 3, and stores
     * the given identity and ticket information.
     * </p>
     *
     * @param visitorId the unique numeric ID
     * @param fullName the visitor's full name
     * @param gender the visitor's gender text
     * @param contactNumber the phone number
     * @param registrationDate the registration date text
     * @param ticketCost the ticket cost value
     * @param ticketType the ticket type (Standard or Elite)
     */
    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber,
                              String registrationDate, double ticketCost, String ticketType) {
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;
        this.visitCount = 0;
        this.rewardPoints = 0.0;
        this.cancelCount = 0;
        this.buyCount = 0;
        this.discountAmount = 0.0;
        this.finalPrice = 0.0;
        this.refundableAmount = 0.0;
        this.isActive = false;
        this.isBought = false;
        this.cancellationReason = "";
        this.cancelLimit = 3;
        this.artworkName = null;
        this.artworkPrice = 0.0;
    }
   /*this is the getter method to allow other classes
    to read visitor data and  Accessors Accesor for it */
    
    public int getVisitorId() 
    { return visitorId; }
    public String getFullName()
     { return fullName; }
    public String getGender()
     { return gender; }
    public String getContactNumber()
    { return contactNumber; }
    public String getRegistrationDate() 
    { return registrationDate; }
    public double getTicketCost()
     { return ticketCost; }
    public String getTicketType()
     { return ticketType; }
    public int getVisitCount() 
    { return visitCount; }
    public double getRewardPoints()
     { return rewardPoints; }
    public int getCancelLimit()
     { return cancelLimit; }
    public int getCancelCount() 
    { return cancelCount; }
    public String getCancellationReason()
     { return cancellationReason; }
    public double getRefundableAmount() 
    { return refundableAmount; }
    public boolean isActive() 
    { return isActive; }
    public boolean isBought()
     { return isBought; }
    public int getBuyCount()
     { return buyCount; }
    public double getFinalPrice()
     { return finalPrice; }
    public double getDiscountAmount()
     { return discountAmount; }
    public String getArtworkName() 
    { return artworkName; }
    public double getArtworkPrice() 
    { return artworkPrice; }
    // Updates the visitor's full name. 
    public void setFullName(String fullName) { this.fullName = fullName; }
    //  Updates the visitor's gender.
    public void setGender(String gender) { this.gender = gender; }
    // Updates the visitor's contact number.
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    /**
     * Marks a visit for the visitor and activates the account.
     * <p>
     * Increases the visit count by one and sets the active status to true.
     * </p>
     *
     * @return void
     */
    public void logVisit() {
        visitCount += 1;
        isActive = true;
    }

     /**
     * Allows a visitor to purchase an artwork.
     * <p>
     * Must be implemented by child classes. Should handle price, reward points,
     * discounts, and purchase status.
     * </p>
     *
     * @param artworkName the name of the artwork
     * @param artworkPrice the price of the artwork
     * @return a message describing the result of the purchase
     */
    public abstract String buyProduct(String artworkName, double artworkPrice);
    
    /**
     * Computes the discount for a visitor's purchase.
     * <p>
     * Must be implemented by child classes. Discount rules  by visitor type.
     * </p>
     *
     * @return the calculated discount amount
     */
    public abstract double calculateDiscount();

      /**
     * Computes the reward points earned from a purchase.
     * <p>
     * Must be implemented by child classes. Reward points rules vary by visitor type.
     * </p>
     *
     * @return total reward points after the update
     */
    public abstract double calculateRewardPoint();

    /**
     * Cancels a purchased artwork.
     * <p>
     * Must be implemented by child classes. Updates cancel count, refund,
     * and purchase status.
     * </p>
     *
     * @param artworkName the name of the artwork to cancel
     * @param cancellationReason the reason for cancellation
     * @return a message describing the result of cancellation
     */
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    
    /**
     * Generates a bill for the visitor.
     * <p>
     * Must be implemented by child classes. Should include artwork details,
     * discount, final price, and optionally export to file or console.
     * </p>
     *
     * @return void
     */
    public abstract void generateBill();

    /**
     * Prints all visitor details in a readable format.
     * <p>
     * Shows IDs, personal information, ticket info, visit stats,
     * purchase status, discount/final price and artwork details.
     * </p>
     *
     * @return void
     */
    public void display() {
        System.out.println("Visitor Details");
        System.out.println(" ID: " + visitorId);
        System.out.println(" Name: " + fullName);
        System.out.println(" Gender: " + gender);
        System.out.println(" Contact Number: " + contactNumber);
        System.out.println(" Registration Date: " + registrationDate);
        System.out.println(" Ticket Type: " + ticketType);
        System.out.println(" Ticket Cost: " + ticketCost);
        System.out.println(" Visit Count: " + visitCount);
        System.out.println(" Reward Points: " + rewardPoints);
        System.out.println(" Cancel Limit: " + cancelLimit);
        System.out.println(" Cancel Count: " + cancelCount);
        System.out.println(" Cancellation Reason: " + (cancellationReason == null ? "" : cancellationReason));
        System.out.println(" Refundable Amount: " + refundableAmount);
        System.out.println(" Active: " + isActive);
        System.out.println(" Bought: " + isBought);
        System.out.println(" Buy Count: " + buyCount);
        System.out.println(" Final Price: " + finalPrice);
        System.out.println(" Discount Amount: " + discountAmount);
        System.out.println(" Artwork Name: " + (artworkName == null ? "" : artworkName));
        System.out.println(" Artwork Price: " + artworkPrice);
    }
    
    /**
     * Formats the visitor details as a single table row for saving to file.
     * <p>
     * The row contains identity, contact, date, plan, price, attendance,
     * loyalty points, active flag, purchases, discount, final paid, and artwork.
     * </p>
     *
     * @return a formatted single-line summary suitable for file output
     */
    @Override
    public String toString() {
        return String.format(
            "%-5d %-15s %-10s %-15s %-12s %-10s %-8.2f %-10d %-12.2f %-8s %-10d %-12.2f %-12.2f %-15s",
            visitorId, fullName, gender, contactNumber, registrationDate, ticketType, ticketCost,
            visitCount, rewardPoints, (isActive ? "Active" : "Inactive"), buyCount, discountAmount,
            finalPrice, (artworkName == null ? "-" : artworkName)
        );
    }
}
