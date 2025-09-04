package com.shopperstack.ecommerce.IEndpoint;

public interface ShopperIEndPoints {
     public String REGISTERSHOPPER="/shoppers";
     public String FINDSHOPPERDATA="/shoppers/{shopperId}";
     public String UPDATESHOPPERDATA="/shoppers/{shopperId}";
     public String GENERATEURLFORFORGETPASSWORD="/users/forgot-password";
     public String LOGIN="/users/login";
     public String RESETPASSWORD="/users/reset-password";
     //PRODUCT
     public String VIEWPRODUCT="/products/alpha";
     //WISHLIST
     public String ADDPRODUCTTOWISHLIST="/shoppers/{shopperID}/wishlist";
     public String GETWISHLIST="/shoppers/{shopperID}/wishlist";
     public String DELETEPRODUCTFROMWISHLIST="/shoppers/{shopperID}/wishlist/{productID}";
     
     //CART
     public String ADDPRODUCTTOCART="/shoppers/{shopperID}/carts";
     public String GETCART="/shoppers/{shopperID}/carts";
     public String UPDATECART="/shoppers/{shopperID}/carts/{itemID}";
     //ADDRESS
     public String ADDADDRESS="/shoppers/{shopperID}/address";
     public String GETADDRESS="/shoppers/{shopperID}/address/{addressID}";
     public String UPDATEADDRESS="/shoppers/{shopperID}/address/{addressID}";
     //ORDDER
     public String ADDORDER="/shoppers/{shopperID}/orders";
     public String GETORDER="/shoppers/{shopperID}/orders";
     public String GETINVOICE="/shoppers/{shopperID}/orders/{orderId}/invoice";
     public String UPDATEORDERSTATUS="/shoppers/{shopperID}/orders/{orderId}";
     //REVIEW
     public String GIVEREVIEW="/reviews";
     public String GETREVIEW="/reviews/{productId}";
     public String UPDATEREVIEW="/reviews/{reviewId}";
     //DELETE
     public String DELETEADDRESS="/shoppers/{shopperID}/address/{addressID}";
     public String DELETEREVIEW="/reviews/{reviewId}";
}
