# Library borrowing: offline queue and sync

Works with no signal at the self-service desk and syncs decision results to your server whenever a connection appears.

## If it doesn't work

| Symptom | Likely cause |
|---|---|
| "no licence" in logcat | `face.license` is missing from `local.properties` |
| Build cannot find the SDK classes | the aar is not in `app/libs/` |
| Everything is rejected as not live | testing on an emulator or a photo of a screen; use a real phone and a real face |
| Slow or frozen UI | an engine call is running on the main thread; use `FaceEngine.worker` |
| Right person keeps failing | lighting, or an enrolment photo that is old or blurry. Children outgrow their enrolment photo quickly. Re-enrol under-16s once a year. |

## Setup

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Plug in an arm64 phone and run the `app` configuration.
5. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Notes

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
