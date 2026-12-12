package com.earlln.screengolf.update

import android.app.Activity

/** 스토어 빌드: 업데이트는 Play 스토어가 맡는다 (앱 안에서 APK 를 받지 않음) */
object UpdateHook {
    @Suppress("UNUSED_PARAMETER") fun onCreate(activity: Activity) {}
    @Suppress("UNUSED_PARAMETER") fun onResume(activity: Activity) {}
}
