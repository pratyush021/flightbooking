
Existing apps: 

1. Trip.com 
2. Traveloka 
3. Skyscanner 



for each flight, there will be metadata that will include luggage details, extra charges for 
    additional luggage, etc. 

    The seating chart can be different for each flight. [not necessary now] 

    Users don't have to register/login to see the flight prices and add passangers. 

Flight search: 

1. Origin 
2. Destination 
3. Departure date 
4. Return date (optional) 
5. Adults 
6. Children
7. Class 

Flight results: 
1. Airline 
2. Flight number 
3. Departure 
4. Arrival
5. Duration 
6. Stops 
7. Baggage Allowance 
8. Price 
9. Discount (if any)

Booking: 
1. Passanger Details 
2. Contact information 
3. Passport information 
4. Payment 
5. booking status 
6. Ticket status

curl -X POST --compressed "https://api.duffel.com/air/offer_requests" \
-H "Accept-Encoding: gzip" \
-H "Accept: application/json" \
-H "Content-Type: application/json" \
-H "Duffel-Version: v2" \
-H "Authorization: Bearer $DUFFLE_ACCESS_TOKEN" \
-d '{
  "data": {
    "slices" : [
      {
        "origin": "NYC",
        "destination": "ATL",
        "departure_date": "2021-06-21"
      },
      {
        "origin": "ATL",
        "destination": "NYC",
        "departure_date": "2021-07-21"
      }
    ],
    "passengers": [{ "type": "adult" }, { "type": "adult" }, { "age": 1 }],
    "cabin_class": "business"
  }
}