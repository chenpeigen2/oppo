package com.oplus.systemui.keyguard;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Presentation;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.ConnectedDisplayConstraintLayoutKeyguardPresentation;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.keyguard.OplusKeyguardDisplayManagerEx;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.miragewindow.OplusMirageWindowManager;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CalendarUtils;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplus.systemui.keyguard.view.KeyguardPresentationRoot;
import com.oplus.systemui.keyguard.view.PcPresentation;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardDisplayManagerExImpl extends OplusKeyguardDisplayManagerEx {
    private static final String ACTION_WAKEUP_TIME_TICK = "com.android.systemui.presentation.WAKEUP_TIME_TICK";
    private static final String ACTIVITY_PRELOAD_DISPLAY = "ActivityPreloadDisplay";
    private static final String CAST_LOCKSCREEN_KEY = "cast_lockscreen_version";
    public static final Companion Companion = new Companion();
    private static final String KEY_DISPLAY_IDS = "connect_to_pc_displayIds";
    private static final String PUTT_DISPLAY = "OplusPuttDisplay";
    private static final String TAG = "KeyguardDisplayManagerExImpl";
    private List<String> isNotScreenCastDisplayList;
    public boolean isStartedWakeup;
    public boolean isSupportReverseCast;
    public final int lastOrientation;
    public int lastPresentationDensity;
    public int lastPresentationHeight;
    public int lastPresentationWidth;
    private AlarmManager mAlarmManager;
    private TextClock mClockView;
    private final Context mContext;
    private TextView mDate;
    private DisplayManager mDisplayService;
    private final Lazy mKeyguardDisplayManagerLazy;
    private final Lazy mKeyguardSecurityModelWrapperLazy;
    public int mLastDensity;
    public int mLastHeight;
    public int mLastWidth;
    private final Lazy mPresentationInputViewControllerFactory;
    private PendingIntent mWakeupIntent;
    private final BroadcastReceiver mWakeupReceiver;
    private final OplusKeyguardDisplayManagerExImpl$observer$1 observer;
    private final Lazy oplusKeyguardViewMediatorExImpl;
    private List<String> pcDisplayIds = CollectionsKt__CollectionsKt.emptyList();
    private final OplusKeyguardDisplayManagerExImpl$reverseCastVersionObserver$1 reverseCastVersionObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final boolean getDEBUG() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$onAttachedToWindow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardDisplayManagerExImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusKeyguardDisplayManagerExImpl.access$startWakeup(this.this$0);
                    break;
                default:
                    this.this$0.stopWakeup();
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0095  */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$observer$1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$reverseCastVersionObserver$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OplusKeyguardDisplayManagerExImpl(android.content.Context r3, dagger.Lazy r4, dagger.Lazy r5, dagger.Lazy r6, dagger.Lazy r7) {
        /*
            r2 = this;
            r2.<init>()
            r2.mContext = r3
            r2.mKeyguardDisplayManagerLazy = r4
            r2.oplusKeyguardViewMediatorExImpl = r5
            r2.mKeyguardSecurityModelWrapperLazy = r6
            r2.mPresentationInputViewControllerFactory = r7
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r2.pcDisplayIds = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$observer$1 r5 = new com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$observer$1
            r5.<init>(r4)
            r2.observer = r5
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            r4.<init>(r6)
            com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$reverseCastVersionObserver$1 r6 = new com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$reverseCastVersionObserver$1
            r6.<init>(r4)
            r2.reverseCastVersionObserver = r6
            android.content.ContentResolver r4 = r3.getContentResolver()
            java.lang.String r7 = "connect_to_pc_displayIds"
            android.net.Uri r7 = android.provider.Settings.Secure.getUriFor(r7)
            r0 = 0
            r4.registerContentObserver(r7, r0, r5, r0)
            r2.updateDisplayIds()
            android.content.res.Resources r4 = r3.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.orientation
            r2.lastOrientation = r4
            java.lang.Class<android.hardware.display.DisplayManager> r4 = android.hardware.display.DisplayManager.class
            java.lang.Object r4 = r3.getSystemService(r4)
            android.hardware.display.DisplayManager r4 = (android.hardware.display.DisplayManager) r4
            r2.mDisplayService = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2130903222(0x7f0300b6, float:1.7413256E38)
            java.lang.String[] r4 = r4.getStringArray(r5)
            java.util.List r4 = kotlin.collections.ArraysKt___ArraysKt.toMutableList(r4)
            r2.isNotScreenCastDisplayList = r4
            monitor-enter(r2)
            com.oplus.keyguard.utils.KeyguardUtils$Companion r4 = com.oplus.keyguard.utils.KeyguardUtils.Companion     // Catch: java.lang.Throwable -> Lc0
            int r5 = r4.getInitialDisplayDensity()     // Catch: java.lang.Throwable -> Lc0
            r2.mLastDensity = r5     // Catch: java.lang.Throwable -> Lc0
            int r5 = r4.getRealScreenWidth()     // Catch: java.lang.Throwable -> Lc0
            r2.mLastWidth = r5     // Catch: java.lang.Throwable -> Lc0
            int r4 = r4.getRealScreenHeight()     // Catch: java.lang.Throwable -> Lc0
            r2.mLastHeight = r4     // Catch: java.lang.Throwable -> Lc0
            monitor-exit(r2)
            android.content.ContentResolver r4 = r3.getContentResolver()
            java.lang.String r5 = "cast_lockscreen_version"
            java.lang.String r4 = android.provider.Settings.Secure.getString(r4, r5)
            if (r4 == 0) goto L95
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L95
            r5 = 1
            if (r4 != r5) goto L95
            goto L96
        L95:
            r5 = r0
        L96:
            r2.isSupportReverseCast = r5
            java.lang.String r4 = "KeyguardDisplayManagerExImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "init: isSupportReverseCast="
            r7.<init>(r1)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r4, r5)
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r4 = "cast_lockscreen_version"
            android.net.Uri r4 = android.provider.Settings.Secure.getUriFor(r4)
            r3.registerContentObserver(r4, r0, r6, r0)
            com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$mWakeupReceiver$1 r3 = new com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl$mWakeupReceiver$1
            r3.<init>()
            r2.mWakeupReceiver = r3
            return
        Lc0:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl.<init>(android.content.Context, dagger.Lazy, dagger.Lazy, dagger.Lazy, dagger.Lazy):void");
    }

    public static final void access$startWakeup(OplusKeyguardDisplayManagerExImpl oplusKeyguardDisplayManagerExImpl) {
        AlarmManager alarmManager;
        AlarmManager alarmManager2;
        if (oplusKeyguardDisplayManagerExImpl.isStartedWakeup) {
            KgdLogUtil.i(TAG, "startWakeup return, isStartedWakeup");
            return;
        }
        oplusKeyguardDisplayManagerExImpl.isStartedWakeup = true;
        Intent intent = new Intent(ACTION_WAKEUP_TIME_TICK);
        intent.setPackage(oplusKeyguardDisplayManagerExImpl.mContext.getPackageName());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(intent.getAction());
        oplusKeyguardDisplayManagerExImpl.mContext.registerReceiver(oplusKeyguardDisplayManagerExImpl.mWakeupReceiver, intentFilter, 2);
        PendingIntent pendingIntent = oplusKeyguardDisplayManagerExImpl.mWakeupIntent;
        if (pendingIntent != null && (alarmManager2 = oplusKeyguardDisplayManagerExImpl.mAlarmManager) != null) {
            alarmManager2.cancel(pendingIntent);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(oplusKeyguardDisplayManagerExImpl.mContext, 0, intent, 335544320);
        oplusKeyguardDisplayManagerExImpl.mWakeupIntent = broadcast;
        if (broadcast == null || (alarmManager = oplusKeyguardDisplayManagerExImpl.mAlarmManager) == null) {
            return;
        }
        alarmManager.setExactAndAllowWhileIdle(0, CalendarUtils.getNextRtcTime(), broadcast);
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public Presentation createPresentation(Display display, KeyguardDisplayManager keyguardDisplayManager) {
        KgdLogUtil.i(TAG, "createPresentation: displayId=" + display.getDisplayId() + ", isSupportReverseCast=" + this.isSupportReverseCast);
        return isPcDisplay(Integer.valueOf(display.getDisplayId())) ? new PcPresentation(this.mContext, this.isSupportReverseCast, display, this.mKeyguardSecurityModelWrapperLazy, this.mPresentationInputViewControllerFactory) : super.createPresentation(display, keyguardDisplayManager);
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public void doOnCreate(Presentation presentation) {
        TextView textView;
        this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        this.mDate = (TextView) presentation.findViewById(R.id.keyguard_date);
        this.mClockView = (TextClock) presentation.findViewById(R.id.default_clock_view);
        if (presentation instanceof ConnectedDisplayConstraintLayoutKeyguardPresentation) {
            KeyguardPresentationRoot keyguardPresentationRoot = (KeyguardPresentationRoot) presentation.findViewById(R.id.presentation_root);
            if (keyguardPresentationRoot != null) {
                ConnectedDisplayConstraintLayoutKeyguardPresentation connectedDisplayConstraintLayoutKeyguardPresentation = (ConnectedDisplayConstraintLayoutKeyguardPresentation) presentation;
                keyguardPresentationRoot.setForceDrawable(connectedDisplayConstraintLayoutKeyguardPresentation.getDisplay());
                connectedDisplayConstraintLayoutKeyguardPresentation.setRootView(keyguardPresentationRoot);
            } else {
                KgdLogUtil.i(TAG, "doOnCreate: presentation_root is null");
            }
        }
        WeatherInfoParseHelper.TimeInfo localTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(this.mContext);
        if (localTimeInfo == null || (textView = this.mDate) == null) {
            return;
        }
        textView.setText(localTimeInfo.getDateInfo());
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public int getLayoutId() {
        return R.layout.keyguard_presentation;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa  */
    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleDisplayChange(int r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl.handleDisplayChange(int):void");
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public void handleMoveTextRunnable(View view) {
        TextView textView;
        view.setVisibility(0);
        WeatherInfoParseHelper.TimeInfo localTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(this.mContext);
        if (localTimeInfo == null || (textView = this.mDate) == null) {
            return;
        }
        textView.setText(localTimeInfo.getDateInfo());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int handleMoveTextRunnableX(android.view.View r9, int r10, int r11) {
        /*
            r8 = this;
            int r0 = r9.getWidth()
            java.lang.String r1 = "KeyguardDisplayManagerExImpl"
            if (r10 < r0) goto L11
            int r2 = super.handleMoveTextRunnableX(r9, r10, r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L5c
        L11:
            android.widget.TextView r2 = r8.mDate
            r3 = 0
            if (r2 == 0) goto L2b
            int r2 = r2.getWidth()
            android.widget.TextClock r4 = r8.mClockView
            if (r4 == 0) goto L2b
            int r4 = r4.getWidth()
            int r2 = java.lang.Math.max(r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L2c
        L2b:
            r2 = r3
        L2c:
            if (r2 == 0) goto L5b
            int r3 = r2.intValue()
            int r3 = r0 - r3
            int r3 = r3 / 2
            int r3 = r11 - r3
            double r4 = java.lang.Math.random()
            int r6 = r2.intValue()
            int r6 = r10 - r6
            double r6 = (double) r6
            double r4 = r4 * r6
            int r4 = (int) r4
            int r3 = r3 + r4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ", clockContentWidth: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r2)
        L5b:
            r2 = r3
        L5c:
            java.lang.String r3 = ", mUsableWidth: "
            java.lang.String r4 = ", x: "
            java.lang.String r5 = "handleMoveTextRunnableX X, clockLayoutWidth: "
            java.lang.StringBuilder r0 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r5, r0, r10, r3, r4)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            if (r2 == 0) goto L77
            int r8 = r2.intValue()
            return r8
        L77:
            int r8 = super.handleMoveTextRunnableX(r9, r10, r11)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardDisplayManagerExImpl.handleMoveTextRunnableX(android.view.View, int, int):int");
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public int handleMoveTextRunnableY(View view, int i, int i2) {
        int iHandleMoveTextRunnableY;
        if (view.getHeight() == 0) {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("handleMoveTextRunnableY clock height = ", view.getHeight(), i2, ", marginTop: ", TAG);
            iHandleMoveTextRunnableY = i2;
        } else {
            iHandleMoveTextRunnableY = super.handleMoveTextRunnableY(view, i, i2);
        }
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(iHandleMoveTextRunnableY, TAG, FloatList$$ExternalSyntheticOutline0.m("handleMoveTextRunnableY clock height = ", view.getHeight(), i2, ", marginTop: ", ", y = "));
        return iHandleMoveTextRunnableY;
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public final boolean isAodEnable() {
        return AodData.getInstance(this.mContext).isAodEnable();
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public boolean isKeyguardShowable(Display display) {
        List<String> list;
        String name = display.getName();
        KeyguardVFXController$$ExternalSyntheticOutline0.m("isKeyguardShowable  displayName: ", name, TAG);
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(this.mContext).getSupportSubDisplay() && companion.getInstance(this.mContext).getSecondaryDisplayId() == display.getDisplayId()) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on the sub display");
            return false;
        }
        if (PUTT_DISPLAY.equals(display.getName())) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on the OplusPuttDisplay");
            return false;
        }
        if (display.getType() == 1) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on the internal-type display");
            return false;
        }
        if (OplusMirageWindowManager.getInstance().getMirageDisplayCastMode(display.getDisplayId()) == 5) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on ocar");
            return false;
        }
        if (FeatureOption.INSTANCE.getSGameScreenOffActPreload() && ACTIVITY_PRELOAD_DISPLAY.equals(display.getName())) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on the ActivityPreloadDisplay");
            return false;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (point.x == 1 && point.y == 1) {
            KgdLogUtil.i(TAG, "Do not show KeyguardPresentation on the invalid size display:" + display);
            return false;
        }
        name.getClass();
        if (!TextUtils.isEmpty(name) && (list = this.isNotScreenCastDisplayList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith(name, (String) it.next(), false)) {
                    KgdLogUtil.i(TAG, "is not screen cast, no need show Presentation");
                    return false;
                }
            }
        }
        KeyguardViewMediator keyguardViewMediator = ((OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExImpl.get()).getKeyguardViewMediator();
        if (keyguardViewMediator == null || keyguardViewMediator.mShowing || !keyguardViewMediator.mDeviceInteractive) {
            return true;
        }
        KgdLogUtil.i(TAG, "Do not show KeyguardPresentation, keyguard not showing and device is interactive");
        return false;
    }

    public final boolean isPcDisplay(Integer num) {
        KgdLogUtil.i(TAG, "pcDisplayIds: " + this.pcDisplayIds + " displayId: " + num);
        return CollectionsKt___CollectionsKt.contains(this.pcDisplayIds, num.toString());
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public final void onAttachedToWindow() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public final void onDetachedFromWindow() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    @Override // com.android.keyguard.OplusKeyguardDisplayManagerEx
    public final void stopWakeup() {
        AlarmManager alarmManager;
        if (!this.isStartedWakeup) {
            KgdLogUtil.i(TAG, "stopWakeup return, not started");
            return;
        }
        this.isStartedWakeup = false;
        PendingIntent pendingIntent = this.mWakeupIntent;
        if (pendingIntent != null && (alarmManager = this.mAlarmManager) != null) {
            alarmManager.cancel(pendingIntent);
        }
        this.mContext.unregisterReceiver(this.mWakeupReceiver);
    }

    public final void updateDisplayIds() {
        List<String> listSplit;
        String stringForUser = Settings.Secure.getStringForUser(this.mContext.getContentResolver(), KEY_DISPLAY_IDS, 0);
        if (TextUtils.isEmpty(stringForUser)) {
            listSplit = CollectionsKt__CollectionsKt.emptyList();
        } else {
            stringForUser.getClass();
            listSplit = StringsKt__StringsKt.split(stringForUser, new char[]{';'}, false, (6 & 4) != 0 ? 0 : 2);
        }
        this.pcDisplayIds = listSplit;
    }
}
