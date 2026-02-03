/**
 * Standard Visitor Class
 * @Author Ashray Bastola
 * 2025-08-29
 */

// This class handles regular visitors with basic benefits

public class StandardVisitor extends ArtGalleryVisitor {
    private boolean isEligibleForDiscountUpgrade;
    private final int visitLimit;
    private float discountPercent;

    /**
     * Builds a Standard visitor with default discount rules.
     * <p>
     * Calls the parent constructor and sets: visitLimit = 5, discountPercent = 0.10,
     * and eligibility flag = false.
     * </p>
     *
     * @param visitorId the unique numeric ID
     * @param fullName the visitor's full name
     * @param gender the visitor's gender text
     * @param contactNumber the phone number
     * @param registrationDate the registration date text
     * @param ticketCost the ticket cost value
     * @param ticketType the ticket type (Standard)
     */
    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber,
                           String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.visitLimit = 5;
        this.discountPercent = 0.10f;
        this.isEligibleForDiscountUpgrade = false;
    }

    public boolean getIsEligibleForDiscountUpgrade() { return isEligibleForDiscountUpgrade; }
    public int getVisitLimit() { return visitLimit; }
    public float getDiscountPercent() { return discountPercent; }

    // Check if visitor can get better discount after enough visits

    /**
     * Checks if a Standard visitor is eligible for discount upgrade based on visit count.
     * <p>
     * If visitor has reached the visit limit (5 visits), upgrades discount percentage 
     * from 10% to 15% and marks them as eligible for upgrade.
     * </p>
     *
     * @return true if upgrade is successful, false otherwise
     */
    /**
     * Checks if visits have reached the upgrade threshold and adjusts discount.
     * <p>
     * When visitCount ≥ visitLimit, marks eligible and sets discountPercent to 0.15.
     * </p>
     *
     * @return true if eligible after check, otherwise false
     */
    public boolean checkDiscountUpgrade() {
        if (visitCount >= visitLimit) {
            isEligibleForDiscountUpgrade = true;
            discountPercent = 0.15f;
        }
        return isEligibleForDiscountUpgrade;
    }

    /**
     * Allows a Standard visitor to purchase an artwork if they are active and haven't bought the same artwork before.
     * <p>
     * This method validates the visitor's active status and checks for duplicate purchases.
     * If conditions are met, it updates the visitor's purchase status and artwork details.
     * </p>
     *
     * @param artworkName the name of the artwork to purchase
     * @param artworkPrice the price of the artwork in currency units
     * @return a success message if purchase is completed, or an error message if conditions are not met
     */
    // Buy artwork - standard visitors get basic purchase validation
    /**
     * Lets an active Standard visitor buy an artwork and prevents duplicates.
     * <p>
     * Records artwork name/price, marks bought, and increases buyCount
     * when the purchase is valid.
     * </p>
     *
     * @param artworkName the artwork to buy
     * @param artworkPrice the price of the artwork
     * @return success or error message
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
            return "Artwork '" + artworkName + "' purchased successfully.";
        }
        return "The same artwork has already been purchased.";
    }

    /**
     * Calculates the discount amount for a Standard visitor based on their current discount percentage.
     * <p>
     * Checks if visitor has made a purchase, then applies the current discount percentage 
     * (10% initially, 15% after upgrade) to the artwork price and updates final price.
     * </p>
     *
     * @return the calculated discount amount in currency units
     */
    // Calculate discount - standard visitors get 10% or 15% after upgrade
    /**
     * Calculates discount for Standard visitor and updates final price.
     * <p>
     * Applies 10% by default or 15% after upgrade eligibility.
     * </p>
     *
     * @return the discount amount, or 0 if no purchase
     */
    @Override
    public double calculateDiscount() {
        if (!isBought) {
            return 0.0;
        }
        checkDiscountUpgrade();
        discountAmount = artworkPrice * discountPercent;
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    }

    /**
     * Calculates and adds reward points for a Standard visitor based on their final purchase price.
     * <p>
     * If visitor has made a purchase, calculates reward points as 5 times the final price 
     * and adds to existing points, then returns the new total.
     * </p>
     *
     * @return the updated total reward points
     */
    // Calculate reward points - standard visitors get 5x final price
    /**
     * Adds reward points at Standard rate (5× final price).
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
        rewardPoints += (finalPrice * 5);
        return rewardPoints;
    }

    /**
     * Resets a Standard visitor's account after too many cancellations.
     * <p>
     * Deactivates the visitor, removes upgrade eligibility, and sets
     * visit count, cancel count, and reward points to zero.
     * </p>
     *
     * @return void
     */
    private void terminateVisitor() {
        isActive = false;
        isEligibleForDiscountUpgrade = false;
        visitCount = 0;
        cancelCount = 0;
        rewardPoints = 0.0;
    }

    /**
     * Allows a Standard visitor to cancel their artwork purchase with a refund and reason.
     * <p>
     * Checks cancellation limits, verifies artwork name, calculates refund (90% of price), 
     * deducts reward points, and updates visitor status. Terminates account if limit exceeded.
     * </p>
     *
     * @param artworkName the name of the artwork to cancel
     * @param cancellationReason the reason for cancellation
     * @return a success message with refund amount or an error message
     */
    // Cancel purchase - standard visitors get 90% refund
    /**
     * Cancels a Standard purchase with 10% fee and updates status.
     * <p>
     * Reduces reward points by 5× final price and updates counts.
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
            refundableAmount = artworkPrice - (artworkPrice * 0.10);
            if (finalPrice > 0.0) {
                rewardPoints -= (finalPrice * 5);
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
     * Generates a bill summary for the Standard visitor's purchase and displays it to the console.
     * <p>
     * Checks if visitor has made a purchase, then prints visitor details, artwork information, 
     * discount amount, and final price to the console.
     * </p>
     */
    /**
     * Generates and prints a simple bill for a completed purchase.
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
     * Displays all Standard visitor details.
     * <p>
     * Calls the parent display and then prints upgrade eligibility,
     * visit limit, and current discount percent.
     * </p>
     *
     * @return void
     */
    @Override
    public void display() {
        super.display();
        System.out.println("- Eligible For Discount Upgrade: " + isEligibleForDiscountUpgrade);
        System.out.println("- Visit Limit: " + visitLimit);
        System.out.println("- Discount Percent: " + discountPercent);
    }
}
