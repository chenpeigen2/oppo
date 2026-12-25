package com.oplus.systemui.navigationbar.gesture;

import android.graphics.RectF;
import android.hardware.input.InputManagerGlobal;
import android.os.SystemClock;
import android.util.Singleton;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusInputInjector implements LauncherProxyService.LauncherProxyListener {
    public static final AnonymousClass1 sOplusInputInjectorSingleton = new AnonymousClass1();
    public RectF mScreenRegion;
    public boolean mShouldInject;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.OplusInputInjector$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends Singleton {
        public final Object create() {
            OplusInputInjector oplusInputInjector = new OplusInputInjector();
            oplusInputInjector.mScreenRegion = new RectF();
            oplusInputInjector.mShouldInject = true;
            return oplusInputInjector;
        }
    }

    public static OplusInputInjector getInstance() {
        return (OplusInputInjector) sOplusInputInjectorSingleton.get();
    }

    public final void injectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List list) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("injectAllEvent down: ");
            sb.append(motionEvent);
            sb.append(" up: ");
            sb.append(motionEvent2);
            sb.append(" ,events = ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(list.isEmpty() ? 0 : list.size(), LogUtil.TAG_NAVBAR, "OplusInputInjector", sb);
        }
        if (motionEvent != null) {
            injectMotionEvent(motionEvent);
        }
        while (!list.isEmpty()) {
            injectMotionEvent((MotionEvent) list.remove(0));
        }
        if (motionEvent2 != null) {
            injectMotionEvent(motionEvent2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void injectMotionEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.gesture.OplusInputInjector.injectMotionEvent(android.view.MotionEvent):void");
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List list) {
        injectAllEvent(motionEvent, motionEvent2, list);
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "OplusInputInjector", "notifyInjectEvent down: " + motionEvent + " up: " + motionEvent2);
        }
        if (motionEvent != null) {
            injectMotionEvent(motionEvent);
        }
        if (motionEvent2 != null) {
            injectMotionEvent(motionEvent2);
        }
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void notifyKeyEvent(int i) {
        int i2;
        if (LogUtil.getNormalDebug()) {
            i2 = i;
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i2, "notifyKeyEvent key: = ", LogUtil.TAG_NAVBAR, "OplusInputInjector");
        } else {
            i2 = i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        InputManagerGlobal.getInstance().injectInputEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i2, 0, 0, -1, 0, 72, 257), 0);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        InputManagerGlobal.getInstance().injectInputEvent(new KeyEvent(jUptimeMillis2, jUptimeMillis2, 1, i, 0, 0, -1, 0, 72, 257), 0);
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
        super.setAssistantOverridesRequested(iArr);
    }
}
