package com.andersenlab.easyfin.uikit.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.andersenlab.easyfin.uikit.R

val Roboto = FontFamily(
    Font(R.font.roboto_regular, FontWeight.Normal, FontStyle.Normal),
    Font(R.font.roboto_medium, FontWeight.Medium),
    Font(R.font.roboto_bold, FontWeight.Bold),
)

/** Headings **/

val h1HeadlineBoldTextStyle = TextStyle(
    fontSize = 34.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Bold,
    fontStyle = FontStyle.Normal,
)

val h2HeadlineBoldTextStyle = TextStyle(
    fontSize = 28.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Bold,
    fontStyle = FontStyle.Normal,
)

val h3HeadlineMediumTextStyle = TextStyle(
    fontSize = 22.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

val h3HeadlineRegularTextStyle = TextStyle(
    fontSize = 22.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val h4HeadlineMediumTextStyle = TextStyle(
    fontSize = 18.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

val h4HeadlineSemiBoldTextStyle = TextStyle(
    fontSize = 18.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.SemiBold,
    fontStyle = FontStyle.Normal,
)

val s1SubtitleTextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

val s2SubtitleTextStyle = TextStyle(
    fontSize = 14.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

/** Paragraph styles and Links **/

val body1TextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val body2TextStyle = TextStyle(
    fontSize = 14.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val body3TextStyle = TextStyle(
    fontSize = 10.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val buttonRegularTextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val buttonMediumTextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

val buttonBoldTextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Bold,
    fontStyle = FontStyle.Normal,
)

val captionTextStyle = TextStyle(
    fontSize = 12.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val captionSmallTextStyle = TextStyle(
    fontSize = 10.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val overlineTextStyle = TextStyle(
    fontSize = 10.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

val tagMediumTextStyle = TextStyle(
    fontSize = 12.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Normal,
)

val helpTextStyle = TextStyle(
    fontSize = 12.sp,
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontStyle = FontStyle.Normal,
)

/*
// For possible future usage in app Theme:

val Typography = Typography(
    titleLarge = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Medium,
        fontStyle = FontStyle.Normal,
        fontSize = 22.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Normal,
        fontSize = 20.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Medium,
        fontStyle = FontStyle.Normal,
        fontSize = 16.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Italic,
        fontSize = 14.sp,
    ),

    bodyLarge = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Normal,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Normal,
        fontSize = 14.sp,
    ),

    labelLarge = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Medium,
        fontStyle = FontStyle.Italic,
        fontSize = 16.sp,
    ),

    labelSmall = TextStyle(
        fontFamily = Roboto,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Normal,
        fontSize = 10.sp,
    ),

)
 */
