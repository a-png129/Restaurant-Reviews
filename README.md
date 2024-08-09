
# Restaurant Review Manager

## Project Proposal
For my term project, I want to create an application that allows users to keep a personal log of restaurant reviews. Users will be able to create restaurants, specifying the name and address, and add these restaurants to a list of restaurants in the Manager app. To each restaurant, the user will be able to add a review, rating their experience out of 10 and writing any additional comments. Filtering options will allow users to view only their **rated** restaurants if they are looking for a go-to favourite, or view only their **unrated** restaurants if they are looking to try something new.  

Personally, I really enjoy visiting different restaurants and documenting new experiences, and I believe this application can be useful to anyone else who feels the same. As a forgetful and indecisive person, the documentation of restaurant reviews will help me make quick, easy decisions the next time someone asks me for food recommendations or the next time I’m deciding where I should eat for lunch.  

## User Stories
- As a user, I want to be able to add a restaurant to my list of restaurants in the manager app and specify the restaurant name and address.  
- As a user, I want to be able to view the list of restaurant names in the manager app.  
- As a user, I want to be able to filter my view to see only unreviewed restaurants or only reviewed restaurants.  
- As a user, I want to be able to select a restaurant name in my collection and view it in detail (restaurant name, restaurant address, rating, and comments).  
- As a user, I want to be able to add a review to a selected restaurant in the manager app, giving it a rating out of 10 and writing my comments.  
- As a user, I want to have the option to load and save the state of the application.  

## Instructions for Grader
- You can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking the "Add Restaurant" button and inputting the restaurant's name and location, as prompted. 
- You can generate the second required action related to the user story "displaying a subset of the Xs that satisfy some criterion" by clicking the "Filter Options" button and selecting either "Unreviewed", "Reviewed", or all restaurants. (To add a review to a restaurant, select the restaurant in the list, click the "View Restaurant" button, and then the "Add Review" button in the Restaurant Details pop up window.)
- You can locate my visual component by clicking the "View Restaurant" button for a restaurant that is reviewed (instructions above to add a review). The visual component is the star image that represents the corresponding rating.
- You can save the state of my application by clicking the "Save File" button in the main window.
- You can reload the state of my application by clicking the "Load File" button in the main window.

## Phase 4: Task 2
Tue Aug 06 15:28:00 PDT 2024
Added restaurant: McDonald's.

Tue Aug 06 15:28:00 PDT 2024
Returned all restaurants to view.

Tue Aug 06 15:28:14 PDT 2024
Added restaurant: Triple O's.

Tue Aug 06 15:28:14 PDT 2024
Returned all restaurants to view.

Tue Aug 06 15:28:25 PDT 2024
Added new review for: McDonald's.

Tue Aug 06 15:28:30 PDT 2024
Returned reviewed restaurants to view.

Tue Aug 06 15:29:01 PDT 2024
Modified review for: McDonald's.

Tue Aug 06 15:29:25 PDT 2024
Returned all restaurants to view.

## Phase 4: Task 3
Looking at my UML class diagram, I noticed a few triangles of associations, which signalled to me that there is a higher level of coupling in those areas. One of the areas I looked closer at was the triangle between Restaurant, Review, and RestaurantGUI. Currently, RestaurantGUI has a field for Restaurant, which makes sense. It also has a field for Review, however, for convenient access to that restaurant’s review. This association is unnecessary, as RestaurantGUI could gain access to the review indirectly through Restaurant. So, one way I could refactor this to reduce coupling is removing the association from RestaurantGUI to Review, and relying solely on the association from RestaurantGUI to Restaurant. The tradeoff is that there are many places where a review’s information is accessed in RestaurantGUI, and calling restaurant.getReview.getRating(), for example, would be less convenient than review.getRating().

I also noticed, however, that the current RestaurantGUI class is not very cohesive because it is handling operations for the restaurant as a whole, as well as the restaurant’s review, which has its own set of operations. To improve cohesion, I could remove the association from RestaurantGUI to Review, and instead associate RestaurantGUI with a new class, ReviewGUI. This ReviewGUI would then have an association to Review. Delegating the responsibilities of the Review to a separate ReviewGUI class would improve cohesion, while still maintaining a direct access point to Review for convenience. However, the tradeoff with this design is that it does not solve the issue of coupling, as there are still many associations between these four classes. 
