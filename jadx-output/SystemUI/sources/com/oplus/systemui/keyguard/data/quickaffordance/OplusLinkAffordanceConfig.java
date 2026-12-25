package com.oplus.systemui.keyguard.data.quickaffordance;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.content.OplusIntent;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.utils.Util;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusLinkAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    public static final String KEY_REQUEST_QUICK_START = "request_quick_start";
    public static final String START_EXTRA_KEY = "StartFromKeyguard";
    public static final String TAG = "OplusLinkAffordanceConfig";
    private final Context curContext;
    private Drawable iconDrawable;
    private final String key;
    private final Lazy launcherApps$delegate;
    private final Flow lockScreenState;
    private final PackageManager mPm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig$childrenModeFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusLinkAffordanceConfig$childrenModeFlow$1$callback$1 oplusLinkAffordanceConfig$childrenModeFlow$1$callback$1 = new OplusLinkAffordanceConfig$childrenModeFlow$1$callback$1();
                oplusLinkAffordanceConfig$childrenModeFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ChannelExt channelExt = ChannelExt.INSTANCE;
                Uri uri = Util.ROM_UPDATE_CONTENT_URI;
                channelExt.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(ChildrenModeObserver.getInstance().mIsChildrenMode), OplusLinkAffordanceConfig.TAG, "init childrenModeFlow");
                ChildrenModeObserver.getInstance().addListener(oplusLinkAffordanceConfig$childrenModeFlow$1$callback$1);
                OplusLinkAffordanceConfig$$ExternalSyntheticLambda0 oplusLinkAffordanceConfig$$ExternalSyntheticLambda0 = new OplusLinkAffordanceConfig$$ExternalSyntheticLambda0(i2);
                oplusLinkAffordanceConfig$$ExternalSyntheticLambda0.f$0 = oplusLinkAffordanceConfig$childrenModeFlow$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusLinkAffordanceConfig$childrenModeFlow$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusLinkAffordanceConfig$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public OplusLinkAffordanceConfig(Context context) {
        super(context);
        this.curContext = context;
        this.key = "";
        this.lockScreenState = FlowKt.flowOf(KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE);
        OplusLinkAffordanceConfig$$ExternalSyntheticLambda0 oplusLinkAffordanceConfig$$ExternalSyntheticLambda0 = new OplusLinkAffordanceConfig$$ExternalSyntheticLambda0(0);
        oplusLinkAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.launcherApps$delegate = LazyKt__LazyJVMKt.lazy(oplusLinkAffordanceConfig$$ExternalSyntheticLambda0);
        this.mPm = getContext().getPackageManager();
    }

    public final Flow childrenModeFlow() {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(2, null));
    }

    public String getClassName() {
        return "";
    }

    public ComponentName getComponentName() {
        return null;
    }

    public final Context getCurContext() {
        return this.curContext;
    }

    public Intent getHandleStartIntent() {
        return new Intent();
    }

    public Drawable getIcon() {
        return null;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    public final LauncherApps getLauncherApps() {
        return (LauncherApps) this.launcherApps$delegate.getValue();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    public final PackageManager getMPm() {
        return this.mPm;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public boolean getOnTriggeredWithKeyguardExit() {
        return false;
    }

    public String getPackageName() {
        return "";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return 0;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    public String getTitle() {
        return null;
    }

    public final boolean isAvailable() {
        return (TextUtils.isEmpty(getPackageName()) || AffordanceUtils.isAppUnavailable(getContext(), getPackageName(), getClassName(), false)) ? false : true;
    }

    public final boolean isNeedMultiAppChooser() {
        List multiAppUids;
        return (OplusIntent.getOplusFlags(getHandleStartIntent()) & 2048) == 0 && ActivityManager.getCurrentUser() == 0 && (multiAppUids = OplusMultiAppManager.getInstance().getMultiAppUids(getPackageName())) != null && !multiAppUids.isEmpty() && OplusMultiAppManager.getInstance().getMultiAppAccessMode(getPackageName()) == 0;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return "";
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
    }

    public final void setQuickStartIfNeed(Intent intent, boolean z) {
        if (z) {
            return;
        }
        intent.putExtra(KEY_REQUEST_QUICK_START, true);
    }
}
