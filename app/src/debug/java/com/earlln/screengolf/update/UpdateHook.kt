package com.earlln.screengolf.update

import android.app.Activity

/**
 * 테스트 빌드: GitHub Releases 'latest' 의 EarllnScreenGolf-test.apk 가 새로 올라오면 알리고 받아서 설치.
 * (스토어 빌드는 Play 스토어가 업데이트를 맡으므로 src/release 의 빈 UpdateHook 을 쓴다)
 */
object UpdateHook {
    private const val REPO = "earlln/earllnScreenGolf"
    fun onCreate(activity: Activity) = AppUpdater.checkOnLaunch(activity, REPO)
    fun onResume(activity: Activity) = AppUpdater.onResume(activity)
}
