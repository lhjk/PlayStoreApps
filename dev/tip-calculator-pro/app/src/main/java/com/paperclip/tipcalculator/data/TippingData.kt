package com.paperclip.tipcalculator.data

data class CountryTippingInfo(
    val countryCode: String,
    val countryName: String,
    val currency: String,
    val standardTip: String,
    val restaurantTip: String,
    val taxiTip: String,
    val hotelTip: String,
    val notes: String
)

object TippingData {
    val countries = listOf(
        CountryTippingInfo(
            countryCode = "US",
            countryName = "United States",
            currency = "USD",
            standardTip = "15-20%",
            restaurantTip = "15-20% at restaurants. 18% is standard, 20% for good service. Check if gratuity is included for groups of 6+.",
            taxiTip = "10-15% of fare. Round up to nearest dollar for short rides.",
            hotelTip = "$1-2 per bag for porters, $2-5 per night for housekeeping.",
            notes = "Tipping is expected and factored into wages. Not tipping is considered rude."
        ),
        CountryTippingInfo(
            countryCode = "GB",
            countryName = "United Kingdom",
            currency = "GBP",
            standardTip = "10-12.5%",
            restaurantTip = "10-12.5% at restaurants. Some add service charge automatically (usually 12.5%).",
            taxiTip = "10% or round up to nearest pound.",
            hotelTip = "£1-2 per bag, optional for housekeeping.",
            notes = "Tipping is appreciated but not mandatory. Service charge often included in London."
        ),
        CountryTippingInfo(
            countryCode = "CA",
            countryName = "Canada",
            currency = "CAD",
            standardTip = "15-20%",
            restaurantTip = "15-20% at restaurants. Similar to US customs but slightly more relaxed.",
            taxiTip = "10-15% of fare.",
            hotelTip = "$1-2 per bag, $2-5 per night for housekeeping.",
            notes = "Similar to US. Provincial sales tax is separate from tip."
        ),
        CountryTippingInfo(
            countryCode = "AU",
            countryName = "Australia",
            currency = "AUD",
            standardTip = "Optional",
            restaurantTip = "Not expected but appreciated. 10% for good service at upscale places.",
            taxiTip = "Round up to nearest dollar or 5-10%.",
            hotelTip = "Not expected. $1-2 for porters if desired.",
            notes = "Workers earn living wages. Tipping is truly optional and not built into pricing."
        ),
        CountryTippingInfo(
            countryCode = "JP",
            countryName = "Japan",
            currency = "JPY",
            standardTip = "Not expected",
            restaurantTip = "Generally not expected and can be awkward. Exception: high-end ryokans may include service charge.",
            taxiTip = "Not expected. Drivers will return exact change.",
            hotelTip = "Not expected. Exceptional service at luxury hotels may warrant a small gift.",
            notes = "Exceptional service is standard. Tipping can be seen as rude or confusing."
        )
    )
    
    fun getCountryByCode(code: String): CountryTippingInfo? {
        return countries.find { it.countryCode == code }
    }
}