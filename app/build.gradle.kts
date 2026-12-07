plugins { id("com.android.application") }
 android { namespace = "com.portfolio.field"; compileSdk = 35
 defaultConfig { applicationId = "com.portfolio.field"; minSdk = 26; targetSdk = 34; versionCode = 1; versionName = "1.0" }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }

 }
 dependencies {
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
testImplementation("junit:junit:4.13.2")
implementation("androidx.activity:activity:1.9.3")
implementation("androidx.lifecycle:lifecycle-livedata:2.8.7")
}
