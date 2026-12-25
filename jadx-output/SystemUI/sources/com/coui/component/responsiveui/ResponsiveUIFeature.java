package com.coui.component.responsiveui;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.coui.component.responsiveui.status.FoldingState;
import com.coui.component.responsiveui.status.FoldingStateUtil;
import com.coui.component.responsiveui.status.WindowFeature;
import com.coui.component.responsiveui.status.WindowFeatureUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ResponsiveUIFeature implements IResponsiveUIFeature {
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    private static final String TAG = "ResponsiveUIFeature";
    private static final ConcurrentHashMap<Integer, IResponsiveUIFeature> featureMap;
    private WeakReference<Activity> activityReference;
    private MutableLiveData windowFeatureLiveData = new MutableLiveData();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.component.responsiveui.ResponsiveUIFeature$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements DefaultLifecycleObserver {
        public /* synthetic */ ResponsiveUIFeature this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            super.onCreate(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            super.onDestroy(lifecycleOwner);
            Activity activity = (Activity) this.this$0.activityReference.get();
            if (activity != null) {
                ResponsiveUIFeature.featureMap.remove(Integer.valueOf(activity.hashCode()));
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            super.onPause(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            super.onResume(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            super.onStart(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            super.onStop(lifecycleOwner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final FoldingState getFoldingState(Context context) {
            return FoldingStateUtil.getFoldingState(context);
        }

        public final IResponsiveUIFeature getOrCreate(ComponentActivity componentActivity) {
            int iHashCode = componentActivity.hashCode();
            IResponsiveUIFeature iResponsiveUIFeature = (IResponsiveUIFeature) ResponsiveUIFeature.featureMap.get(Integer.valueOf(iHashCode));
            if (iResponsiveUIFeature != null) {
                return iResponsiveUIFeature;
            }
            ResponsiveUIFeature responsiveUIFeature = new ResponsiveUIFeature(componentActivity, null);
            ResponsiveUIFeature.featureMap.put(Integer.valueOf(iHashCode), responsiveUIFeature);
            return responsiveUIFeature;
        }

        public final boolean isSupportWindowFeature() {
            return WindowFeatureUtil.isSupportWindowFeature();
        }
    }

    public static void $r8$lambda$2XGR6FJLHgGKcL6h1yfG1PGMew8(ResponsiveUIFeature responsiveUIFeature, WindowFeature windowFeature) {
        MutableLiveData mutableLiveData = responsiveUIFeature.windowFeatureLiveData;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mutableLiveData.setValue(windowFeature);
        } else {
            mutableLiveData.postValue(windowFeature);
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable(TAG, 3);
        featureMap = new ConcurrentHashMap<>();
    }

    public ResponsiveUIFeature(ComponentActivity componentActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this.activityReference = new WeakReference<>(componentActivity);
        if (WindowFeatureUtil.isSupportWindowFeature()) {
            WindowFeatureUtil windowFeatureUtil = WindowFeatureUtil.INSTANCE;
            ResponsiveUIFeature$$ExternalSyntheticLambda0 responsiveUIFeature$$ExternalSyntheticLambda0 = new ResponsiveUIFeature$$ExternalSyntheticLambda0();
            responsiveUIFeature$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            windowFeatureUtil.trackWindowFeature(componentActivity, responsiveUIFeature$$ExternalSyntheticLambda0);
        } else if (DEBUG) {
            Log.w(TAG, "[init.isSupportWindowFeature] false");
        }
        Lifecycle lifecycle = componentActivity.getLifecycle();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(anonymousClass2);
    }

    public static final FoldingState getFoldingState(Context context) {
        return Companion.getFoldingState(context);
    }

    public static final IResponsiveUIFeature getOrCreate(ComponentActivity componentActivity) {
        return Companion.getOrCreate(componentActivity);
    }

    public static final boolean isSupportWindowFeature() {
        return Companion.isSupportWindowFeature();
    }

    @Override // com.coui.component.responsiveui.IResponsiveUIFeature
    public MutableLiveData getWindowFeatureLiveData() {
        return this.windowFeatureLiveData;
    }
}
