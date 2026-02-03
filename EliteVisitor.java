/**
 * Elite Visitor Class
 * @Author Ashray Bastola
 * 2025-08-29
 */

// This class handles premium visitors with special benefits

public class EliteVisitor extends ArtGalleryVisitor {
    private boolean assignedPersonalArtAdvisor;
    private boolean exclusiveEventAccess;

    /**
     * Builds an Elite visitor with premium features disabled by default.
     * <p>
     * Calls the parent constructor and sets assignedPersonalArtAdvisor and
     * exclusiveEventAccess to false.
     * </p>
     *
     * @param visitorId the unique numeric ID
     * @param fullName the visitor's full name
     * @param gender the visitor's gender text
     * @param contactNumber the phone number
     * @param registrationDate the registration date text
     * @param ticketCost the ticket cost value
     * @param ticketType the ticket type (Elite)
     */
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber,
                        String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
    }

    public boolean isAssignedPersonalArtAdvisor() { return assignedPersonalArtAdvisor; }
    public boolean isExclusiveEventAccess() { return exclusiveEventAccess; }

    // Assign personal art advisor if visitor has enough reward points
    /**
     * Assigns a personal art advisor to an Elite visitor if they have sufficient reward points.
     * <p>
     * Checks if visitor has more than 5000 reward points. If yes, assigns the advisor 
     * and returns true; otherwise returns false.
     * </p>
     *
     * @return true if advisor is successfully assigned, false otherwise
     */
    public boolean assignPersonalArtAdvisor() {
        if (rewardPoints > 5000) {
            assignedPersonalArtAdvisor = true;
        }
        return assignedPersonalArtAdvisor;
    }

    /**
     * Grants exclusive event access to an Elite visitor if they have an assigned personal art advisor.
     * <p>
     * Checks if visitor has an assigned personal art advisor. If yes, grants exclusive 
     * event access and returns true; otherwise returns false.
     * </p>
     *
     * @return true if access is granted, false otherwise
     */
    /**
     * Grants exclusive event access when an advisor is assigned.
     * <p>
     * If a personal art advisor is present, sets exclusive event access to true
     * and returns the current access status.
     * </p>
     *
     * @return boolean access status
     */
    public boolean exclusiveEventAccess() {
        if (assignedPersonalArtAdvisor) {
            exclusiveEventAccess = true;
        }
        return exclusiveEventAccess;
    }

    /**
     * Allows an Elite visitor to purchase an artwork with enhanced benefits and validation.
     * <p>
     * Performs same validation as Standard visitor but provides Elite-specific success message 
     * and enhanced purchase tracking.
     * </p>
     *
     * @param artworkName the name of the artwork to purchase
     * @param artworkPrice the price of the artwork in currency units
     * @return a success message indicating Elite purchase or an error message
     */
    // Buy artwork - elite visitors get premium purchase experience
    /**
     * Lets an active Elite visitor buy an artwork and prevents duplicates.
     * <p>
     * Records artwork name/price, marks bought, and increases buyCount
     * when the purchase is valid.
     * </p>
     *
     * @param artworkName the artwork to buy
     * @param artworkPrice the price of the artwork
     * @return success or error message (elite themed)
     */
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!isActive) {
            return "Please log a visit to activate before purchase.";
        }
        if (!isBought || this.artworkName == null || !this.artworkName.equals(artworkName)) {
            this.artworkName = artworkName;
            this.artworkPrice = artworkPrice;
            this.isBought = true;
            this.buyCount += 1;
            return "Artwork '" + artworkName + "' purchased successfully (Elite).";
        }
        return "The same artwork has already been purchased.";
    }

    /**
     * Calculates the discount amount for an Elite visitor with a higher discount rate.
     * <p>
     * Applies a 40% discount rate to the artwork price for Elite visitors, 
     * significantly higher than Standard visitors' rate.
     * </p>
     *
     * @return the calculated discount amount in currency units
     */
    // Calculate discount - elite visitors get 40% discount
    /**
     * Calculates discount for Elite visitor and updates final price (40% rate).
     * <p>
     * Returns zero if no purchase exists.
     * </p>
     *
     * @return the discount amount, or 0 if no purchase
     */
    @Override
    public double calculateDiscount() {
        if (!isBought) {
            return 0.0;
        }
        discountAmount = artworkPrice * 0.40;
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    }

    /**
     * Calculates and adds reward points for an Elite visitor with enhanced point earning.
     * <p>
     * Awards 10 times the final price as reward points for Elite visitors, 
     * double the rate given to Standard visitors.
     * </p>
     *
     * @return the updated total reward points
     */
    // Calculate reward points - elite visitors get 10x final price
    /**
     * Adds reward points at Elite rate (10× final price).
     * <p>
     * Ensures final price is computed before adding points.
     * </p>
     *
     * @return the updated total reward points
     */
    @Override
    public double calculateRewardPoint() {
        if (!isBought) {
            return rewardPoints;
        }
        if (finalPrice <= 0.0) {
            calculateDiscount();
        }
        rewardPoints += (finalPrice * 10);
        return rewardPoints;
    }

    /**
     * Resets an Elite visitor's account and removes special privileges.
     * <p>
     * Deactivates the visitor, clears advisor/access flags, and sets
     * visit, cancel, and reward counters to zero.
     * </p>
     *
     * @return void
     */
    private void terminateVisitor() {
        isActive = false;
        assignedPersonalArtAdvisor = false;
        exclusiveEventAccess = false;
        visitCount = 0;
        cancelCount = 0;
        rewardPoints = 0.0;
    }

    // Cancel purchase - elite visitors get 95% refund
    /**
     * Cancels an Elite purchase with 5% fee and updates status.
     * <p>
     * Reduces reward points by 10× final price and updates counts.
     * </p>
     *
     * @param artworkName the artwork to cancel
     * @param cancellationReason the reason for cancel
     * @return result message with refund or error
     */
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (cancelCount >= cancelLimit) {
            terminateVisitor();
            return "Cancellation limit reached. Account terminated.";
        }
        if (buyCount == 0) {
            return "There is no product to cancel.";
        }
        if (this.artworkName != null && this.artworkName.equals(artworkName)) {
            refundableAmount = artworkPrice - (artworkPrice * 0.05);
            if (finalPrice > 0.0) {
                rewardPoints -= (finalPrice * 10);
                if (rewardPoints < 0) rewardPoints = 0.0;
            }
            this.cancellationReason = cancellationReason;
            this.artworkName = null;
            this.artworkPrice = 0.0;
            this.isBought = false;
            this.cancelCount += 1;
            this.buyCount -= 1;
            if (buyCount < 0) buyCount = 0;
            return "Cancellation successful. Refundable Amount: " + refundableAmount;
        }
        return "Artwork name is incorrect.";
    }

    /**
     * Generates and prints a simple bill for an Elite visitor purchase.
     * <p>
     * If a purchase exists, prints ID, name, artwork, price, discount,
     * and final price to the console. Otherwise prints a no‑purchase note.
     * </p>
     *
     * @return void
     */
    @Override
    public void generateBill() {
        if (!isBought) {
            System.out.println("No purchase to generate bill.");
            return;
        }
        System.out.println("Visitor ID: " + visitorId);
        System.out.println("Visitor Name: " + fullName);
        System.out.println("Artwork Name: " + artworkName);
        System.out.println("Artwork Price: " + artworkPrice);
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Price: " + finalPrice);
    }

   /**
   * Displays detailed information of an Elite visitor to the console.
   * <p>
   * Prints all standard visitor attributes via the superclass `display()` method,
   * then adds Elite-specific information including whether a personal art advisor
   * is assigned and whether the visitor has exclusive event access.
   * </p>
   *
   * @return void
   */
    @Override
    public void display() {
        super.display();
        System.out.println(" Assigned Personal Art Advisor: " + assignedPersonalArtAdvisor);
        System.out.println("Exclusive Event Access: " + exclusiveEventAccess);
    }
}
