const { Duffel } = require("@duffel/api");


const duffel = new Duffel({
    token: process.env.DUFFLE_ACCESS_TOKEN
});


async function searchFlights() {
  try {
    const offerRequest = await duffel.offerRequests.create({
      slices: [
        {
          origin: 'HYD',
          destination: 'LON',
          departure_date: '2027-12-15',
        },
      ],
      passengers: [{ type: 'adult' }],
      cabin_class: 'economy',
    });

    console.log('Offers found:', offerRequest.data.offers.length);
  } catch (error) {
    console.error('Duffel API Error:', error.errors);
  }
}


searchFlights();