package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.manager.GestureBGThreadManager;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.gesture.sidegesture.EventInterceptInjectHelper;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureMistouchPreventionObserver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SwipeUpGestureManager {
    public static volatile SwipeUpGestureManager sInstance;
    public final SwipeUpGestureManager$$ExternalSyntheticLambda0 mCancelTimeOutRunnable;
    public final Context mContext;
    public int mRotation;
    public final SideGestureConfigurationEx mSideGestureConfigurationEx;
    public final SwipeUpGesturePostProcess mSwipeUpGesturePostprocess;
    public final SwipeUpGesturePreProcess mSwipeUpGesturePreprocess;
    public final Handler mSwipeUpGestureUIHandler;
    public final SystemGesturesPointerTraceDetector mSystemGesturesPointerTraceDetector;
    public int mGestureDownState = 1001;
    public boolean mIsSendDownEvent = false;
    public boolean mHasMoveEvent = false;
    public MotionEvent mCancelEvent = null;
    public boolean mIsValidTouchEvent = false;
    public int mBottomGestureAreaHeight = 0;
    public int mScreenHeight = 0;
    public int mScreenWidth = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.swipeupgesture.SwipeUpGestureManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 {
        public /* synthetic */ SwipeUpGestureManager this$0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwipeUpGestureManager(Context context) {
        this.mRotation = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SwipeUpGestureManager$$ExternalSyntheticLambda0 swipeUpGestureManager$$ExternalSyntheticLambda0 = new SwipeUpGestureManager$$ExternalSyntheticLambda0();
        swipeUpGestureManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelTimeOutRunnable = swipeUpGestureManager$$ExternalSyntheticLambda0;
        this.mContext = context;
        this.mRotation = context.getResources().getConfiguration().windowConfiguration.getDisplayRotation();
        Handler handler = new Handler(OplusThreadFactoryImpl.INSTANCE.buildNewThread("SwipeUPGestureUI", -8).getLooper());
        this.mSwipeUpGestureUIHandler = handler;
        Handler gestureBGHandler = GestureBGThreadManager.INSTANCE.getGestureBGHandler();
        SwipeUpGesturePreProcess swipeUpGesturePreProcess = new SwipeUpGesturePreProcess();
        swipeUpGesturePreProcess.mLastEventTime = 0L;
        swipeUpGesturePreProcess.mScreenHeight = 0;
        swipeUpGesturePreProcess.mScreenWidth = 0;
        swipeUpGesturePreProcess.mSwipeActionState = 4000;
        swipeUpGesturePreProcess.mContext = context;
        swipeUpGesturePreProcess.mSwipeUpGestureManager = this;
        this.mSwipeUpGesturePreprocess = swipeUpGesturePreProcess;
        SwipeUpGesturePostProcess swipeUpGesturePostProcess = new SwipeUpGesturePostProcess();
        swipeUpGesturePostProcess.mHasSwipeOnceInMisTouch = false;
        SwipeUpGesturePostProcess$$ExternalSyntheticLambda0 swipeUpGesturePostProcess$$ExternalSyntheticLambda0 = new SwipeUpGesturePostProcess$$ExternalSyntheticLambda0();
        swipeUpGesturePostProcess$$ExternalSyntheticLambda0.f$0 = swipeUpGesturePostProcess;
        VarHandle.storeStoreFence();
        swipeUpGesturePostProcess.mUpGestureMistouchStateListener = swipeUpGesturePostProcess$$ExternalSyntheticLambda0;
        SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 swipeUpGesturePostProcess$$ExternalSyntheticLambda1 = new SwipeUpGesturePostProcess$$ExternalSyntheticLambda1(0 == true ? 1 : 0);
        swipeUpGesturePostProcess$$ExternalSyntheticLambda1.f$0 = swipeUpGesturePostProcess;
        VarHandle.storeStoreFence();
        swipeUpGesturePostProcess.mMisTouchRunnable = swipeUpGesturePostProcess$$ExternalSyntheticLambda1;
        SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 swipeUpGesturePostProcess$$ExternalSyntheticLambda12 = new SwipeUpGesturePostProcess$$ExternalSyntheticLambda1(1);
        swipeUpGesturePostProcess$$ExternalSyntheticLambda12.f$0 = swipeUpGesturePostProcess;
        VarHandle.storeStoreFence();
        swipeUpGesturePostProcess.mBackEventRunnable = swipeUpGesturePostProcess$$ExternalSyntheticLambda12;
        SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 swipeUpGesturePostProcess$$ExternalSyntheticLambda13 = new SwipeUpGesturePostProcess$$ExternalSyntheticLambda1(2);
        swipeUpGesturePostProcess$$ExternalSyntheticLambda13.f$0 = swipeUpGesturePostProcess;
        VarHandle.storeStoreFence();
        swipeUpGesturePostProcess.mHomeEventRunnable = swipeUpGesturePostProcess$$ExternalSyntheticLambda13;
        swipeUpGesturePostProcess.mBackgroundHandler = gestureBGHandler;
        swipeUpGesturePostProcess.mContext = context;
        swipeUpGesturePostProcess.mSwipeUpGestureManager = this;
        ArrayList arrayList = new ArrayList();
        swipeUpGesturePostProcess.mMisTouchAppWhiteList = arrayList;
        arrayList.add("com.tencent.tmgp.sgame");
        swipeUpGesturePostProcess.mMisTouchAppWhiteList.add("com.tencent.tmgp.WePop");
        swipeUpGesturePostProcess.mMisTouchAppWhiteList.add("com.tencent.wod");
        SwipeUpGestureMistouchPreventionObserver swipeUpGestureMistouchPreventionObserver = SwipeUpGestureMistouchPreventionObserver.INSTANCE;
        swipeUpGesturePostProcess.mMistouchEnable = swipeUpGestureMistouchPreventionObserver.getSwipeUpGestureMistouchPrevention() == 1;
        swipeUpGestureMistouchPreventionObserver.addListener(swipeUpGesturePostProcess$$ExternalSyntheticLambda0);
        NavStateObserver.INSTANCE.addListener(swipeUpGesturePostProcess$$ExternalSyntheticLambda0);
        this.mSwipeUpGesturePostprocess = swipeUpGesturePostProcess;
        SystemGesturesPointerTraceDetector systemGesturesPointerTraceDetector = new SystemGesturesPointerTraceDetector();
        SystemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0 = new SystemGesturesPointerTraceDetector$$ExternalSyntheticLambda0();
        systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0.f$0 = systemGesturesPointerTraceDetector;
        VarHandle.storeStoreFence();
        systemGesturesPointerTraceDetector.mSwipeUpFailRunnable = systemGesturesPointerTraceDetector$$ExternalSyntheticLambda0;
        systemGesturesPointerTraceDetector.mSwipeUpGestureUIHandler = handler;
        systemGesturesPointerTraceDetector.mCallbacks = anonymousClass1;
        systemGesturesPointerTraceDetector.mTopSwipeStartThreshold = context.getResources().getInteger(R.integer.oplus_config_top_gesture_area_height);
        VarHandle.storeStoreFence();
        this.mSystemGesturesPointerTraceDetector = systemGesturesPointerTraceDetector;
        this.mSideGestureConfigurationEx = NavBarUtils.getEdgeBackController(context).mSideGestureConfiguration;
        updateSwipeUpGestureDisplaySize(this.mRotation);
    }

    public static SwipeUpGestureManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (SwipeUpGestureManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SwipeUpGestureManager(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void injectAllEvent() {
        ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).injectAllEvent();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021c A[EDGE_INSN: B:129:0x021c->B:98:0x021c BREAK  A[LOOP:0: B:95:0x020c->B:131:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addPointerEvent(android.view.MotionEvent r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.gesture.swipeupgesture.SwipeUpGestureManager.addPointerEvent(android.view.MotionEvent):void");
    }

    public int getBottomGestureAreaHeight() {
        return this.mBottomGestureAreaHeight;
    }

    public SwipeUpGesturePreProcess getSwipeUpGesturePreprocess() {
        return this.mSwipeUpGesturePreprocess;
    }

    public final void updateSwipeUpGestureDisplaySize(int i) {
        this.mRotation = i;
        SideGestureConfigurationEx sideGestureConfigurationEx = this.mSideGestureConfigurationEx;
        this.mScreenWidth = sideGestureConfigurationEx.getScreenWidth(i);
        this.mScreenHeight = sideGestureConfigurationEx.getScreenHeight(this.mRotation);
        int bottomGestureAreaHeight = sideGestureConfigurationEx.getBottomGestureAreaHeight();
        this.mBottomGestureAreaHeight = bottomGestureAreaHeight;
        float f = this.mScreenHeight;
        SystemGesturesPointerTraceDetector systemGesturesPointerTraceDetector = this.mSystemGesturesPointerTraceDetector;
        systemGesturesPointerTraceDetector.mScreenHeight = f;
        systemGesturesPointerTraceDetector.setSwipeUpThreshold(bottomGestureAreaHeight);
        int i2 = this.mScreenWidth;
        int i3 = this.mScreenHeight;
        SwipeUpGesturePreProcess swipeUpGesturePreProcess = this.mSwipeUpGesturePreprocess;
        swipeUpGesturePreProcess.mScreenHeight = i3;
        swipeUpGesturePreProcess.mScreenWidth = i2;
        this.mSwipeUpGesturePostprocess.getClass();
        if (NavBarUtils.isGestureUpMode()) {
            GestureUpFirstGuideHelper gestureUpFirstGuideHelper = GestureUpFirstGuideHelper.getInstance();
            int i4 = this.mRotation;
            Context context = this.mContext;
            gestureUpFirstGuideHelper.getClass();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "FirstGuideHelper", "notifyRotationChanged:");
            }
            if (NavBarSettingsValueProxy.getUpGestureEnterLandScapeTipsNumber(context) != 0) {
                ThreadManager threadManager = ThreadManager.getInstance();
                GestureUpFirstGuideHelper$$ExternalSyntheticLambda0 gestureUpFirstGuideHelper$$ExternalSyntheticLambda0 = new GestureUpFirstGuideHelper$$ExternalSyntheticLambda0();
                gestureUpFirstGuideHelper$$ExternalSyntheticLambda0.f$0 = gestureUpFirstGuideHelper;
                gestureUpFirstGuideHelper$$ExternalSyntheticLambda0.f$1 = i4;
                gestureUpFirstGuideHelper$$ExternalSyntheticLambda0.f$2 = context;
                VarHandle.storeStoreFence();
                threadManager.postInMainThread(gestureUpFirstGuideHelper$$ExternalSyntheticLambda0);
            }
        }
        StringBuilder sb = new StringBuilder("mScreenHeight:");
        sb.append(this.mScreenHeight);
        sb.append(" mScreenWidth:");
        sb.append(this.mScreenWidth);
        sb.append(" mBottomGestureAreaHeight:");
        sb.append(this.mBottomGestureAreaHeight);
        sb.append(" mRotation:");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mRotation, LogUtil.TAG_NAVBAR, "SwipeUpGestureManager", sb);
    }
}
