package com.oplus.systemui.keyguard;

import android.app.Presentation;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusDisplayPresentationManagerEx;
import com.oplus.systemui.keyguard.view.PcPresentation;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDisplayPresentationManagerExImpl extends OplusDisplayPresentationManagerEx {
    private static final String ACTION_WAKEUP_TIME_TICK = "com.android.systemui.presentation.WAKEUP_TIME_TICK";
    private static final String ACTIVITY_PRELOAD_DISPLAY = "ActivityPreloadDisplay";
    private static final String CAST_LOCKSCREEN_KEY = "cast_lockscreen_version";
    public static final Companion Companion = new Companion();
    private static final String KEY_DISPLAY_IDS = "connect_to_pc_displayIds";
    private static final String OPLUS_CAST_DISPLAY_NAME_HEAD = "com.oplus.cast";
    private static final String PUTT_DISPLAY = "OplusPuttDisplay";
    private static final String TAG = "OplusDisplayPresentationManagerExImpl";
    private final MutableStateFlow _supportReverseCast;
    private final Context context;
    private DisplayManager displayService;
    private List<String> isNotScreenCastDisplayList;
    public boolean isSupportReverseCast;
    private final Lazy mKeyguardSecurityModelWrapperLazy;
    private final Lazy mPresentationInputViewControllerFactory;
    private final Lazy oplusKeyguardViewMediatorExImpl;
    private List<String> pcDisplayIds = CollectionsKt__CollectionsKt.emptyList();
    private final OplusDisplayPresentationManagerExImpl$pcDisplayObserver$1 pcDisplayObserver;
    private final OplusDisplayPresentationManagerExImpl$reverseCastVersionObserver$1 reverseCastVersionObserver;
    private final StateFlow supportReverseCast;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006f  */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$reverseCastVersionObserver$1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$pcDisplayObserver$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OplusDisplayPresentationManagerExImpl(android.content.Context r4, dagger.Lazy r5, dagger.Lazy r6, dagger.Lazy r7) {
        /*
            r3 = this;
            r3.<init>()
            r3.context = r4
            r3.oplusKeyguardViewMediatorExImpl = r5
            r3.mKeyguardSecurityModelWrapperLazy = r6
            r3.mPresentationInputViewControllerFactory = r7
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r3.pcDisplayIds = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.MutableStateFlow r5 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(r5)
            r3._supportReverseCast = r5
            kotlinx.coroutines.flow.StateFlow r5 = kotlinx.coroutines.flow.FlowKt.asStateFlow(r5)
            r3.supportReverseCast = r5
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            r5.<init>(r6)
            com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$reverseCastVersionObserver$1 r6 = new com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$reverseCastVersionObserver$1
            r6.<init>(r5)
            r3.reverseCastVersionObserver = r6
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r7 = android.os.Looper.getMainLooper()
            r5.<init>(r7)
            com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$pcDisplayObserver$1 r7 = new com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl$pcDisplayObserver$1
            r7.<init>(r5)
            r3.pcDisplayObserver = r7
            java.lang.Class<android.hardware.display.DisplayManager> r5 = android.hardware.display.DisplayManager.class
            java.lang.Object r5 = r4.getSystemService(r5)
            android.hardware.display.DisplayManager r5 = (android.hardware.display.DisplayManager) r5
            r3.displayService = r5
            android.content.res.Resources r5 = r4.getResources()
            r0 = 2130903222(0x7f0300b6, float:1.7413256E38)
            java.lang.String[] r5 = r5.getStringArray(r0)
            java.util.List r5 = kotlin.collections.ArraysKt___ArraysKt.toMutableList(r5)
            r3.isNotScreenCastDisplayList = r5
            android.content.ContentResolver r5 = r4.getContentResolver()
            java.lang.String r0 = "cast_lockscreen_version"
            java.lang.String r5 = android.provider.Settings.Secure.getString(r5, r0)
            r1 = 0
            if (r5 == 0) goto L6f
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.NumberFormatException -> L6f
            r2 = 1
            if (r5 != r2) goto L6f
            goto L70
        L6f:
            r2 = r1
        L70:
            r3.isSupportReverseCast = r2
            r3.updateDisplayIds()
            boolean r3 = r3.isSupportReverseCast
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "init: isSupportReverseCast="
            r5.<init>(r2)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r5 = "OplusDisplayPresentationManagerExImpl"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r3)
            android.net.Uri r3 = android.provider.Settings.Secure.getUriFor(r0)
            java.lang.String r0 = "connect_to_pc_displayIds"
            android.net.Uri r0 = android.provider.Settings.Secure.getUriFor(r0)
            android.content.ContentResolver r2 = r4.getContentResolver()     // Catch: java.lang.Exception -> La3
            r2.registerContentObserver(r0, r1, r7, r1)     // Catch: java.lang.Exception -> La3
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Exception -> La3
            r4.registerContentObserver(r3, r1, r6, r1)     // Catch: java.lang.Exception -> La3
            return
        La3:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "register reverseCastVersionObserver e="
            r4.<init>(r6)
            r4.append(r3)
            java.lang.String r3 = ":"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.e(r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl.<init>(android.content.Context, dagger.Lazy, dagger.Lazy, dagger.Lazy):void");
    }

    public static boolean canHostPcCastPresentation() {
        boolean z = UserHandle.myUserId() == 0;
        if (!z) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(UserHandle.myUserId(), "skip PcCast presentation, myUserId=", TAG);
        }
        return z;
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public Presentation createPresentation(Display display) {
        if (!canHostPcCastPresentation()) {
            return null;
        }
        KgdLogUtil.i(TAG, "createPresentation: displayId=" + display.getDisplayId() + ", isSupportReverseCast=" + this.isSupportReverseCast);
        return new PcPresentation(this.context, this.isSupportReverseCast, display, this.mKeyguardSecurityModelWrapperLazy, this.mPresentationInputViewControllerFactory);
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public boolean getIsSupportReverseCast() {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("init: getIsSupportReverseCast=", TAG, this.isSupportReverseCast);
        return this.isSupportReverseCast;
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public StateFlow getSupportReverseCast() {
        return this.supportReverseCast;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isKeyguardShowable(android.view.Display r8) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusDisplayPresentationManagerExImpl.isKeyguardShowable(android.view.Display):boolean");
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public boolean isOplusPcDisplayCast(Integer num) {
        if (canHostPcCastPresentation()) {
            if (isPcDisplay(num)) {
                return true;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                DisplayManager displayManager = this.displayService;
                Display display = displayManager != null ? displayManager.getDisplay(iIntValue) : null;
                if (display != null) {
                    String name = display.getName();
                    if (TextUtils.isEmpty(name)) {
                        return false;
                    }
                    name.getClass();
                    return StringsKt__StringsJVMKt.startsWith(name, OPLUS_CAST_DISPLAY_NAME_HEAD, false);
                }
            }
        }
        return false;
    }

    public final boolean isPcDisplay(Integer num) {
        KgdLogUtil.i(TAG, "pcDisplayIds: " + this.pcDisplayIds + " displayId: " + num);
        return CollectionsKt___CollectionsKt.contains(this.pcDisplayIds, num != null ? num.toString() : null);
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public void registerDisplayListener(DisplayManager.DisplayListener displayListener, Handler handler) {
        DisplayManager displayManager = this.displayService;
        if (displayManager != null) {
            displayManager.registerDisplayListener(displayListener, handler);
        }
    }

    @Override // com.android.systemui.keyguard.OplusDisplayPresentationManagerEx
    public void unregisterDisplayListener(DisplayManager.DisplayListener displayListener) {
        DisplayManager displayManager = this.displayService;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(displayListener);
        }
    }

    public final void updateDisplayIds() {
        List<String> listSplit;
        String stringForUser = Settings.Secure.getStringForUser(this.context.getContentResolver(), KEY_DISPLAY_IDS, 0);
        if (TextUtils.isEmpty(stringForUser)) {
            listSplit = CollectionsKt__CollectionsKt.emptyList();
        } else {
            stringForUser.getClass();
            listSplit = StringsKt__StringsKt.split(stringForUser, new char[]{';'}, false, (6 & 4) != 0 ? 0 : 2);
        }
        this.pcDisplayIds = listSplit;
    }
}
