# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS
C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
- *Changes to **mainscreen.html:** line 14 (title change), lines 15-23 (added CSS styling), line 28 (name change), lines 30 & 62 (products and parts name change)*

Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.


D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
 - *Changes to **mainscreen.html:** line 29 (enabled navigation to about us page)*
 - *Changes to **MainScreenControllerr.java** lines 55-58 (added controller for About page)*
 - *New file - **about.html:** lines 1-37 (created and styled About page)*

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

- *Changes to **BootStrapData.java:** lines 41-96 (added 5 new parts), lines 98-110 (added 5 new products)*
- *Changes to **application.properties:** line 6 (changed database)*

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
*   The “Buy Now” button must be next to the buttons that update and delete products.
*   The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
*   Display a message that indicates the success or failure of a purchase. <br><br>

- *Changes to **mainscreen.html:** line 95 (added Buy Now button)*
- *Changes to **AddProductController.java:** lines 177-190 (added a controller method to handle purchase process)*
- *New file - **Failure.html:** lines 1-31 (created and styled failure page)*
- *New file - **Success.html:** lines 1-31 (created and styled success page)*


G.  Modify the parts to track maximum and minimum inventory by doing the following:
*  Add additional fields to the part entity for maximum and minimum inventory.
*  Modify the sample inventory to include the maximum and minimum fields.
*  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
*  Rename the file the persistent storage is saved to.
*  Modify the code to enforce that the inventory is between or at the minimum and maximum value. <br><br>

- *Changes to **Part.java:** lines 33-38 (set min/max inventory limits),
                            lines 104-118 (added getters & setters for new fields),
                            lines 49 - 54 (updated constructors for new fields)*
- *Changes to **BootStrapData.java:** lines 49-50, 61-62, 73-74, 85-86, 97-98 (updated sample inventory min & max)*
- *Changes to **InhousePart.java & OutsourcedPart.java:** lines 18-19 (added values for min & max inventory)*
- *Changes to **mainscreen.html:** lines 48-49 (added table columns for fields), lines 58-59 (added table rows for fields)*
- *Changes to **InhousePartForm.html:** lines 24-28 (added min & max inventory fields for user entry)*
- *Changes to **OutsourcedPartForm.html:** lines 25-29 (added min & max inventory fields for user entry)*
- *Changes to **application.properties** line 6 (renamed database)*
- *Changes to **Part.java:** lines 137-142 (created validateLimits() method)*
- *Changes to **PartServiceImpl.java:** line 59 (call validateLimits() method)*
- *Changes to **InhousePartServiceImpl.java:** line 54 (call validateLimits() method)*
- *Changes to **OutsourcedPartServiceImpl.java:** line 52 (call validateLimits() method)*


H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
*  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
*  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
*  Display error messages when adding and updating parts if the inventory is greater than the maximum. <br><br>

- *Changes to **AddInhousePartController.java:** lines 42-51 (added validation for min/max inventory)*
- *Changes to **AddOutsourcedPartController.java:** lines 43-52 (added validation for min/max inventory)*
- *Changes to **EnufPartsValidator.java:** lines 36-41 (added validation for part inventory during product update)*


I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package. 
- *Changes made to **PartTest.java:** lines 160-194 (added getMinInv, setMinInv, getMaxInv, and setMaxInv test methods)*


J.  Remove the class files for any unused validators in order to clean your code.
- *Deleted **DeletePartValidator.java***
