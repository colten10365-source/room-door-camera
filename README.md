# room-door-camera — camera gate for guests

Watches the live camera at the lobby tablet and reports one decision per guest per cooldown window.

```
1. aar files -> app/libs/
2. face.license=... in local.properties
3. open in Android Studio, run on an arm64 phone
```

Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.

MIT.
