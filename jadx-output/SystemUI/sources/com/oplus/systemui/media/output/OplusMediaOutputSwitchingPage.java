package com.oplus.systemui.media.output;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.media.dialog.MissingPermissionsWarning;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.content.OplusIntent;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.springtransition.BoundsTransition;
import com.oplus.systemui.qs.base.springtransition.FadeTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransitionDelayManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator;
import com.oplus.systemui.qs.media.OplusQsMediaUtil;
import com.oplus.systemui.qs.media.VolumeSeekBarViewModel;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSwitchingPage extends OplusMediaOutputPage implements MediaSwitchingController.Callback, ConfigurationController.ConfigurationListener, Observer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputSwitchingPage";
    private OplusMediaOutputAdapter adapter;
    private OplusMediaOutputBottomLayout bottomButton;
    public final ConfigurationController configurationController;
    private COUIRecyclerView devicesRecyclerView;
    private OplusOutlineAdapter dialogCornerOutlineAdapter;
    private Outline dialogCornerOutlineLast;
    private final OplusQSDetailDialogProvider dialogProvider;
    private ViewGroup dialogView;
    private final Lazy fadeTransition$delegate;
    private final FrameLayout fullScreenView;
    private AppCompatImageView headerIcon;
    public float headerIconCornerRadius;
    public float headerIconCornerWeight;
    private OplusOutlineAdapter headerIconOplusOutlineAdapter;
    private Outline headerIconOutlineLast;
    private TextView headerSubtitle;
    private TextView headerTitle;
    public boolean isVisibleVolumeSeekBar;
    public boolean lastShowVolumeSeekBar;
    private final Lazy manager$delegate;
    private MediaController mediaController;
    private MediaData mediaData;
    private final MediaDataManager mediaDataManager;
    private final OplusMediaOutputSwitchingPage$mediaDataUpdateListener$1 mediaDataUpdateListener;
    private final MediaSwitchingController mediaSwitchingController;
    private final Lazy moveTransition$delegate;
    public boolean pageVisible;
    private TextView permissionsWarning;
    private final SeekBarViewModel.Factory seekBarViewModelFactory;
    private SeekBarViewModel seekbarViewModel;
    private final Spring springConfig;
    private ImageView volumeMax;
    private ImageView volumeMin;
    private FrameLayout volumeSeekBarParent;
    private VolumeSeekBarViewModel volumeSeekBarViewModel;
    private SeekBar volumeSeekbar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutManagerWrapper extends LinearLayoutManager {
        public LayoutManagerWrapper(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = OplusMediaOutputSwitchingPage.this;
            oplusMediaOutputSwitchingPage.mediaSwitchingController.setRefreshing(false);
            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
            AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(1);
            anonymousClass1.this$0 = oplusMediaOutputSwitchingPage;
            VarHandle.storeStoreFence();
            mainHandler.post(anonymousClass1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDataChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$1$1, reason: invalid class name and collision with other inner class name */
        final class C07431 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusMediaOutputSwitchingPage this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C07441 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusMediaOutputSwitchingPage this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C07451 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

                    public /* synthetic */ C07451(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        switch (this.$r8$classId) {
                            case 0:
                                this.this$0.updateDevicesListLayout(((Boolean) obj).booleanValue());
                                break;
                            default:
                                this.this$0.updateBottomButton(((Boolean) obj).booleanValue(), false);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07441(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusMediaOutputSwitchingPage;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07441(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow audioSharingState = this.this$0.getAudioSharingInteractor().getAudioSharingState();
                        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.this$0;
                        C07451 c07451 = new C07451(0);
                        c07451.this$0 = oplusMediaOutputSwitchingPage;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (audioSharingState.collect(c07451, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusMediaOutputSwitchingPage this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusMediaOutputSwitchingPage;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow audioSharingAvailable = this.this$0.getAudioSharingInteractor().getAudioSharingAvailable();
                        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.this$0;
                        C07441.C07451 c07451 = new C07441.C07451(i2);
                        c07451.this$0 = oplusMediaOutputSwitchingPage;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (audioSharingAvailable.collect(c07451, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07431(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusMediaOutputSwitchingPage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07431 c07431 = new C07431(this.this$0, continuation);
                c07431.L$0 = obj;
                return c07431;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C07441(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusMediaOutputSwitchingPage.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C07431 c07431 = new C07431(OplusMediaOutputSwitchingPage.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c07431, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$2, reason: invalid class name */
    public final class AnonymousClass2 implements OnDataChangeListener {
        public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$onShow$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                switch (this.$r8$classId) {
                    case 0:
                        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0.adapter;
                        if (oplusMediaOutputAdapter != null) {
                            oplusMediaOutputAdapter.updateItems();
                            break;
                        }
                        break;
                    case 1:
                        this.this$0.mediaSwitchingController.refreshDataSetIfNeeded();
                        break;
                    case 2:
                        this.this$0.refresh(true);
                        break;
                    default:
                        this.this$0.refresh(false);
                        break;
                }
            }
        }
    }

    public static Unit $r8$lambda$FsBl7obA1d2sFLMmBYRZYs0DQTI(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage) {
        if (oplusMediaOutputSwitchingPage.pageVisible) {
            oplusMediaOutputSwitchingPage.mediaSwitchingController.start(oplusMediaOutputSwitchingPage);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$ld_uoW2ju5bU47ln_-Vs9Btli6E, reason: not valid java name */
    public static SpringTransitionDelayManager m10270$r8$lambda$ld_uoW2ju5bU47ln_Vs9Btli6E(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage) {
        return new SpringTransitionDelayManager(oplusMediaOutputSwitchingPage.fullScreenView);
    }

    public OplusMediaOutputSwitchingPage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor, MediaSwitchingController mediaSwitchingController, SeekBarViewModel.Factory factory, MediaDataManager mediaDataManager, OplusQSDetailDialogProvider oplusQSDetailDialogProvider) {
        super(context, oplusMediaOutputPageController, outputAudioSharingInteractor);
        this.mediaSwitchingController = mediaSwitchingController;
        this.seekBarViewModelFactory = factory;
        this.mediaDataManager = mediaDataManager;
        this.dialogProvider = oplusQSDetailDialogProvider;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fullScreenView = frameLayout;
        boolean z = false;
        z = false;
        OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 = new OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0(z ? 1 : 0);
        oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.fadeTransition$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0);
        OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda02 = new OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0(1);
        oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.moveTransition$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda02);
        OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda03 = new OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0(2);
        oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.manager$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda03);
        this.springConfig = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "媒体切换音量条显示动画", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
        this.headerIconCornerWeight = 3.0f;
        this.isVisibleVolumeSeekBar = true;
        if (outputAudioSharingInteractor.inAudioSharing() && this.isVisibleVolumeSeekBar) {
            z = true;
        }
        this.lastShowVolumeSeekBar = z;
        OplusMediaOutputSwitchingPage$mediaDataUpdateListener$1 oplusMediaOutputSwitchingPage$mediaDataUpdateListener$1 = new OplusMediaOutputSwitchingPage$mediaDataUpdateListener$1();
        oplusMediaOutputSwitchingPage$mediaDataUpdateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mediaDataUpdateListener = oplusMediaOutputSwitchingPage$mediaDataUpdateListener$1;
        this.adapter = new OplusMediaOutputAdapter(mediaSwitchingController, this, outputAudioSharingInteractor, context);
        this.seekbarViewModel = factory.create();
    }

    public static final void access$bindIconClickEvent(OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage, MediaData mediaData) {
        Intent launchIntentForPackage;
        PendingIntent clickIntent = mediaData != null ? mediaData.getClickIntent() : null;
        if (clickIntent != null) {
            ActivityStarter activityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
            if (activityStarter != null) {
                activityStarter.startPendingIntentDismissingKeyguard(clickIntent);
            }
            OplusQSDetailDialogProvider oplusQSDetailDialogProvider = oplusMediaOutputSwitchingPage.dialogProvider;
            if (oplusQSDetailDialogProvider != null) {
                oplusQSDetailDialogProvider.destroy(false);
                return;
            }
            return;
        }
        if (mediaData == null || (launchIntentForPackage = oplusMediaOutputSwitchingPage.getContext().createContextAsUser(UserHandle.of(mediaData.getUserId()), 0).getPackageManager().getLaunchIntentForPackage(mediaData.getPackageName())) == null) {
            return;
        }
        launchIntentForPackage.addFlags(131072);
        OplusIntent.setOplusFlags(launchIntentForPackage, 2048);
        ActivityStarter activityStarter2 = (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class);
        if (activityStarter2 != null) {
            activityStarter2.startActivity(launchIntentForPackage, true, true);
        }
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider2 = oplusMediaOutputSwitchingPage.dialogProvider;
        if (oplusQSDetailDialogProvider2 != null) {
            oplusQSDetailDialogProvider2.destroy(false);
        }
    }

    private final SpringTransition getFadeTransition() {
        return (SpringTransition) this.fadeTransition$delegate.getValue();
    }

    private final SpringTransitionDelayManager getManager() {
        return (SpringTransitionDelayManager) this.manager$delegate.getValue();
    }

    private final SpringTransition getMoveTransition() {
        return (SpringTransition) this.moveTransition$delegate.getValue();
    }

    public final void createDialogView() throws Resources.NotFoundException {
        CharSequence text;
        CharSequence text2 = null;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.quick_qs_media_output_dialog, (ViewGroup) null);
        this.dialogView = viewGroup;
        viewGroup.setLayoutDirection(getContext().getResources().getConfiguration().getLayoutDirection());
        final float dimension = getContext().getResources().getDimension(R.dimen.qs_detail_bg_corner_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        final float weight = roundParams != null ? roundParams.getWeight() : 3.0f;
        viewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$applyDialogCornerClip$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (this.this$0.dialogCornerOutlineAdapter == null || !Intrinsics.areEqual(this.this$0.dialogCornerOutlineLast, outline)) {
                    this.this$0.dialogCornerOutlineLast = outline;
                    this.this$0.dialogCornerOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                }
                OplusOutlineAdapter oplusOutlineAdapter = this.this$0.dialogCornerOutlineAdapter;
                if (oplusOutlineAdapter != null) {
                    oplusOutlineAdapter.setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension, weight);
                }
            }
        });
        viewGroup.setClipToOutline(true);
        this.volumeSeekBarViewModel = new VolumeSeekBarViewModel(getContext(), new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER)));
        this.volumeSeekBarParent = (FrameLayout) viewGroup.requireViewById(R.id.oplus_media_output_volume_seekbar_parent);
        SeekBar seekBar = (SeekBar) viewGroup.requireViewById(R.id.oplus_media_output_volume_container_progress);
        int i = 0;
        seekBar.setThumbOffset(0);
        VolumeSeekBarViewModel volumeSeekBarViewModel = this.volumeSeekBarViewModel;
        if (volumeSeekBarViewModel != null) {
            volumeSeekBarViewModel.onViewAttached(seekBar);
        }
        this.volumeSeekbar = seekBar;
        this.headerTitle = (TextView) viewGroup.requireViewById(R.id.header_title);
        this.headerSubtitle = (TextView) viewGroup.requireViewById(R.id.header_subtitle);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewGroup.requireViewById(R.id.header_icon);
        this.headerIcon = appCompatImageView;
        if (appCompatImageView != null) {
            float dimension2 = getContext().getResources().getDimension(R.dimen.oplus_media_output_cover_image_radius);
            OplusRoundParams roundParams2 = OplusQsSmoothRoundUtil.getRoundParams(getContext(), dimension2);
            if (roundParams2 != null) {
                dimension2 = roundParams2.getRadius();
            }
            this.headerIconCornerRadius = dimension2;
            this.headerIconCornerWeight = roundParams2 != null ? roundParams2.getWeight() : 3.0f;
            appCompatImageView.setElevation(0.0f);
            appCompatImageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$applyHeaderIconOutlineProvider$1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                        outline.setEmpty();
                        return;
                    }
                    if (this.this$0.headerIconOplusOutlineAdapter == null || !Intrinsics.areEqual(this.this$0.headerIconOutlineLast, outline)) {
                        this.this$0.headerIconOutlineLast = outline;
                        this.this$0.headerIconOplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                    }
                    OplusOutlineAdapter oplusOutlineAdapter = this.this$0.headerIconOplusOutlineAdapter;
                    if (oplusOutlineAdapter != null) {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.this$0;
                        oplusOutlineAdapter.setSmoothRoundRect(0, 0, width, height, oplusMediaOutputSwitchingPage.headerIconCornerRadius, oplusMediaOutputSwitchingPage.headerIconCornerWeight);
                    }
                }
            });
            appCompatImageView.setClipToOutline(true);
        }
        View viewRequireViewById = viewGroup.requireViewById(R.id.icon_click_area);
        this.bottomButton = (OplusMediaOutputBottomLayout) viewGroup.requireViewById(R.id.oplus_media_output_bottom_layout);
        this.permissionsWarning = (TextView) viewGroup.requireViewById(R.id.warning_text);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewGroup.requireViewById(R.id.list_result);
        this.devicesRecyclerView = cOUIRecyclerView;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(new LayoutManagerWrapper(getContext()));
            cOUIRecyclerView.setItemAnimator(new OplusItemSpringAnimator(new OplusMediaOutputItemAnimator(), null));
            cOUIRecyclerView.setMotionEventSplittingEnabled(false);
            cOUIRecyclerView.setAdapter(this.adapter);
            cOUIRecyclerView.setHasFixedSize(false);
        }
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.adapter;
        if (oplusMediaOutputAdapter != null) {
            oplusMediaOutputAdapter.setRecyclerView(this.devicesRecyclerView);
        }
        updateDevicesListLayout(getAudioSharingInteractor().inAudioSharing());
        updateBottomButton(((Boolean) getAudioSharingInteractor().getAudioSharingAvailable().getValue()).booleanValue(), false);
        this.volumeMin = (ImageView) viewGroup.findViewById(R.id.media_output_volume_min);
        this.volumeMax = (ImageView) viewGroup.findViewById(R.id.media_output_volume_max);
        if (BaseQSResPool.globalThemeApplied()) {
            int attrColor = OplusContextUtil.getAttrColor(getContext(), R.attr.couiColorHintNeutral);
            ImageView imageView = this.volumeMin;
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(attrColor));
            }
            ImageView imageView2 = this.volumeMax;
            if (imageView2 != null) {
                imageView2.setImageTintList(ColorStateList.valueOf(attrColor));
            }
        } else if (QsColorUtil.isNeedDarkThemeColor(getContext(), false)) {
            ImageView imageView3 = this.volumeMin;
            if (imageView3 != null) {
                imageView3.setImageTintList(ColorStateList.valueOf(getContext().getColor(R.color.coui_color_primary_neutral_night)));
            }
            ImageView imageView4 = this.volumeMax;
            if (imageView4 != null) {
                imageView4.setImageTintList(ColorStateList.valueOf(getContext().getColor(R.color.coui_color_primary_neutral_night)));
            }
        }
        refreshHeaderMedia();
        TextView textView = this.headerSubtitle;
        if (textView == null || (text = textView.getText()) == null) {
            TextView textView2 = this.headerTitle;
            if (textView2 != null) {
                text2 = textView2.getText();
            }
        } else {
            text2 = text;
        }
        if (text2 != null) {
            ViewExtKt.setTalkBackEnabled(viewRequireViewById, true, text2);
        }
        OplusMediaOutputSwitchingPage$createDialogView$3$2 oplusMediaOutputSwitchingPage$createDialogView$3$2 = new OplusMediaOutputSwitchingPage$createDialogView$3$2(i);
        oplusMediaOutputSwitchingPage$createDialogView$3$2.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(oplusMediaOutputSwitchingPage$createDialogView$3$2);
        boolean z = getContext().getResources().getConfiguration().orientation == 1;
        FeatureOption.INSTANCE.getClass();
        if ((FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled()) || FeatureOption.isTablet() || z) {
            return;
        }
        updateHeaderIconLayoutParams(viewGroup);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void dismissDialog() {
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() throws Resources.NotFoundException {
        if (this.dialogView == null) {
            createDialogView();
            this.fullScreenView.addView(this.dialogView);
        }
        return this.fullScreenView;
    }

    public final boolean isLandscape() {
        boolean z = getContext().getResources().getConfiguration().orientation == 2;
        FeatureOption.INSTANCE.getClass();
        return z && !((FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceStateController.getInstance().isOpenOrHalfOpen()) || FeatureOption.isTablet());
    }

    public final boolean isRealDialog() {
        return this.dialogProvider != null;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(SeekBarViewModel.Progress progress) {
        Integer elapsedTime = progress.getElapsedTime();
        if (elapsedTime != null) {
            updateMediaLyric(elapsedTime.intValue());
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.adapter;
        if (oplusMediaOutputAdapter != null) {
            oplusMediaOutputAdapter.setIsDragging(false);
        }
        this.mediaSwitchingController.setRefreshing(false);
        createDialogView();
        refresh(true);
        this.fullScreenView.removeAllViews();
        this.fullScreenView.addView(this.dialogView);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onDeviceListChanged() {
        AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        this.mediaSwitchingController.notifyStreamVolumeChanged();
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
        this.pageVisible = false;
        this.mediaSwitchingController.stop();
        VolumeSeekBarViewModel volumeSeekBarViewModel = this.volumeSeekBarViewModel;
        if (volumeSeekBarViewModel != null) {
            volumeSeekBarViewModel.onViewDetached();
        }
        COUIRecyclerView cOUIRecyclerView = this.devicesRecyclerView;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(null);
        }
        this.configurationController.removeCallback(this);
        this.mediaDataManager.removeListener(this.mediaDataUpdateListener);
        SeekBarViewModel seekBarViewModel = this.seekbarViewModel;
        if (seekBarViewModel != null) {
            seekBarViewModel.getProgress().removeObserver(this);
            seekBarViewModel.onDestroy();
        }
        this.seekbarViewModel = null;
        getAudioSharingInteractor().removeOnPhoneModeChangedListener();
        AppCompatImageView appCompatImageView = this.headerIcon;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(null);
        }
        this.mediaData = null;
        this.mediaController = null;
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaChanged() {
    }

    public final void onMediaDataChanged(MediaData mediaData) {
        PlaybackState playbackState;
        MediaSession.Token token;
        this.mediaData = mediaData;
        MediaController mediaController = (mediaData == null || (token = mediaData.getToken()) == null) ? null : new MediaController(getContext(), token);
        this.mediaController = mediaController;
        int i = 0;
        boolean z = mediaController != null;
        SeekBarViewModel seekBarViewModel = this.seekbarViewModel;
        if (seekBarViewModel != null) {
            seekBarViewModel.setListening(z);
            Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
            OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1 oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1 = new OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1(i);
            oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1.$it = seekBarViewModel;
            oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1);
        }
        if (z) {
            MediaController mediaController2 = this.mediaController;
            if (mediaController2 != null && (playbackState = mediaController2.getPlaybackState()) != null) {
                updateMediaLyric((int) playbackState.getPosition());
            }
        } else {
            refreshHeaderTitle();
        }
        updateArtwork();
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaStoppedOrPaused() {
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onQuickAccessButtonsChanged() {
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onRouteChanged() {
        AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
        LiveData progress;
        this.mediaSwitchingController.setRefreshing(false);
        this.configurationController.addCallback(this);
        SeekBarViewModel seekBarViewModel = this.seekbarViewModel;
        if (seekBarViewModel != null && (progress = seekBarViewModel.getProgress()) != null) {
            progress.observeForever(this);
        }
        this.mediaDataManager.addListener(this.mediaDataUpdateListener);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.fullScreenView, Dispatchers.getMain(), new AnonymousClass1(null), 2);
        this.pageVisible = true;
        OutputAudioSharingInteractor audioSharingInteractor = getAudioSharingInteractor();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 = new OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0(3);
        oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        audioSharingInteractor.addOnPhoneModeChangedListener(anonymousClass2, oplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0);
    }

    public final void refresh(boolean z) throws Resources.NotFoundException {
        MissingPermissionsWarning missingPermissionsWarning = this.mediaSwitchingController.getMissingPermissionsWarning();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Media")) {
            Log.d("SystemUi--Media", "OplusMediaOutputSwitchingPage-->".concat("refreshWarningSection warningInfo: " + missingPermissionsWarning));
        }
        int i = 1;
        if (missingPermissionsWarning == null) {
            OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout = this.bottomButton;
            if (oplusMediaOutputBottomLayout != null) {
                Button button = oplusMediaOutputBottomLayout.leftButton;
                if (button == null) {
                    button = null;
                }
                button.setVisibility(8);
                oplusMediaOutputBottomLayout.refreshDividerVisibility();
            }
            TextView textView = this.permissionsWarning;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            boolean zBooleanValue = ((Boolean) getAudioSharingInteractor().getAudioSharingAvailable().getValue()).booleanValue();
            String appName = missingPermissionsWarning.getAppName();
            OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout2 = this.bottomButton;
            if (oplusMediaOutputBottomLayout2 != null) {
                String string = getContext().getString(R.string.media_output_dialog_warning_button_fix, appName);
                OplusMediaOutputSwitchingPage$createDialogView$3$2 oplusMediaOutputSwitchingPage$createDialogView$3$2 = new OplusMediaOutputSwitchingPage$createDialogView$3$2(i);
                oplusMediaOutputSwitchingPage$createDialogView$3$2.this$0 = this;
                VarHandle.storeStoreFence();
                oplusMediaOutputBottomLayout2.setLeftButton(string, oplusMediaOutputSwitchingPage$createDialogView$3$2);
            }
            OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout3 = this.bottomButton;
            if (oplusMediaOutputBottomLayout3 != null) {
                oplusMediaOutputBottomLayout3.setVisibility(0);
            }
            TextView textView2 = this.permissionsWarning;
            if (textView2 != null) {
                textView2.setText(getContext().getString(R.string.media_output_dialog_missing_permissions_warning, appName));
            }
            TextView textView3 = this.permissionsWarning;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            updateBottomButton(zBooleanValue, true);
        }
        if (this.mediaSwitchingController.isRefreshing()) {
            return;
        }
        this.mediaSwitchingController.setRefreshing(true);
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.adapter;
        if (oplusMediaOutputAdapter != null) {
            if (oplusMediaOutputAdapter.mIsDragging) {
                this.mediaSwitchingController.setRefreshing(false);
                this.mediaSwitchingController.refreshDataSetIfNeeded();
                return;
            }
            int currentActivePosition = oplusMediaOutputAdapter.getCurrentActivePosition();
            if (z || currentActivePosition < 0 || currentActivePosition >= oplusMediaOutputAdapter.getItemCount()) {
                oplusMediaOutputAdapter.updateItems();
            } else {
                oplusMediaOutputAdapter.notifyItemChanged(currentActivePosition);
            }
        }
    }

    public final void refreshHeaderMedia() {
        MediaMetadata metadata;
        String packageName = this.mediaSwitchingController.getPackageName();
        MediaSession.Token sessionToken = this.mediaSwitchingController.getSessionToken();
        MediaData mediaDataSelectByPackageOrToken = OplusQsMediaUtil.selectByPackageOrToken(packageName, sessionToken);
        if (mediaDataSelectByPackageOrToken != null) {
            onMediaDataChanged(mediaDataSelectByPackageOrToken);
            return;
        }
        if (packageName == null || packageName.length() == 0) {
            onMediaDataChanged(OplusQsMediaUtil.selectPlayingOnes());
            return;
        }
        if (sessionToken == null) {
            onMediaDataChanged(null);
            return;
        }
        this.mediaData = null;
        this.mediaController = new MediaController(getContext(), sessionToken);
        SeekBarViewModel seekBarViewModel = this.seekbarViewModel;
        char c = 1;
        if (seekBarViewModel != null) {
            seekBarViewModel.setListening(true);
            Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
            OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1 oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1 = new OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1(c == true ? 1 : 0);
            oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1.$it = seekBarViewModel;
            oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(oplusMediaOutputSwitchingPage$onMediaDataChanged$2$1);
        }
        MediaController mediaController = this.mediaController;
        MediaDescription description = (mediaController == null || (metadata = mediaController.getMetadata()) == null) ? null : metadata.getDescription();
        CharSequence title = description != null ? description.getTitle() : null;
        if (title == null || title.length() == 0) {
            refreshHeaderTitle();
        } else {
            TextView textView = this.headerSubtitle;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.headerTitle;
            if (textView2 != null) {
                textView2.setText(title);
            }
            TextView textView3 = this.headerSubtitle;
            if (textView3 != null) {
                textView3.setText(description.getSubtitle());
            }
        }
        Bitmap iconBitmap = description != null ? description.getIconBitmap() : null;
        AppCompatImageView appCompatImageView = this.headerIcon;
        if (iconBitmap == null || appCompatImageView == null) {
            updateArtwork();
        } else {
            appCompatImageView.setImageBitmap(iconBitmap);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputSwitchingPage-->".concat("bindHeaderFromSessionToken: title=" + ((Object) title) + " hasArtwork=" + (iconBitmap != null)));
        }
    }

    public final void refreshHeaderTitle() {
        MediaData mediaData = this.mediaData;
        MediaSession.Token token = mediaData != null ? mediaData.getToken() : null;
        TextView textView = this.headerSubtitle;
        if (token == null) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.headerTitle;
            if (textView2 != null) {
                textView2.setText(getContext().getResources().getString(R.string.oplus_qs_media_panel_title_default));
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView3 = this.headerTitle;
        if (textView3 != null) {
            MediaData mediaData2 = this.mediaData;
            textView3.setText(mediaData2 != null ? mediaData2.getSong() : null);
        }
        TextView textView4 = this.headerSubtitle;
        if (textView4 != null) {
            MediaData mediaData3 = this.mediaData;
            textView4.setText(mediaData3 != null ? mediaData3.getArtist() : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateArtwork() {
        /*
            r4 = this;
            androidx.appcompat.widget.AppCompatImageView r0 = r4.headerIcon
            if (r0 != 0) goto L5
            return
        L5:
            com.android.systemui.media.controls.shared.model.MediaData r1 = r4.mediaData
            if (r1 == 0) goto Le
            android.graphics.drawable.Icon r1 = r1.getArtwork()
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 == 0) goto L15
            r0.setImageIcon(r1)
            return
        L15:
            android.content.Context r1 = r4.getContext()
            boolean r1 = com.oplus.systemui.qs.base.util.QsColorUtil.isGlobalThemeApplied(r1)
            r2 = 0
            if (r1 != 0) goto L3f
            android.content.Context r1 = r4.getContext()
            boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r1, r2)
            if (r1 != 0) goto L3f
            boolean r1 = com.oplus.systemui.blur.GaussBlurUtils.isQSGaussBlurDisabled()
            if (r1 == 0) goto L31
            goto L3f
        L31:
            boolean r4 = r4.isLandscape()
            if (r4 == 0) goto L3b
            r4 = 2131236376(0x7f081618, float:1.8088972E38)
            goto L77
        L3b:
            r4 = 2131234407(0x7f080e67, float:1.8084979E38)
            goto L77
        L3f:
            android.content.Context r1 = r4.getContext()
            boolean r1 = com.oplus.systemui.qs.base.util.QsColorUtil.isNeedDarkThemeColor(r1, r2)
            r2 = 2131234408(0x7f080e68, float:1.808498E38)
            r3 = 2131236378(0x7f08161a, float:1.8088977E38)
            if (r1 == 0) goto L59
            boolean r4 = r4.isLandscape()
            if (r4 == 0) goto L57
        L55:
            r4 = r3
            goto L77
        L57:
            r4 = r2
            goto L77
        L59:
            android.content.Context r1 = r4.getContext()
            boolean r1 = com.oplus.util.OplusDarkModeUtil.isNightMode(r1)
            if (r1 == 0) goto L6a
            boolean r4 = r4.isLandscape()
            if (r4 == 0) goto L57
            goto L55
        L6a:
            boolean r4 = r4.isLandscape()
            if (r4 == 0) goto L74
            r4 = 2131236373(0x7f081615, float:1.8088966E38)
            goto L77
        L74:
            r4 = 2131234406(0x7f080e66, float:1.8084977E38)
        L77:
            r0.setImageResource(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage.updateArtwork():void");
    }

    public final void updateBottomButton(boolean z, boolean z2) throws Resources.NotFoundException {
        OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout;
        boolean z3 = true;
        if (!z2 && this.mediaSwitchingController.getMissingPermissionsWarning() == null) {
            z3 = false;
        }
        if (z && (oplusMediaOutputBottomLayout = this.bottomButton) != null) {
            String string = getContext().getResources().getString(R.string.qs_audio_share_title_share_audio);
            OplusMediaOutputSwitchingPage$createDialogView$3$2 oplusMediaOutputSwitchingPage$createDialogView$3$2 = new OplusMediaOutputSwitchingPage$createDialogView$3$2(2);
            oplusMediaOutputSwitchingPage$createDialogView$3$2.this$0 = this;
            VarHandle.storeStoreFence();
            oplusMediaOutputBottomLayout.setRightButton(string, oplusMediaOutputSwitchingPage$createDialogView$3$2);
        }
        if (z || z3) {
            OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout2 = this.bottomButton;
            if (oplusMediaOutputBottomLayout2 != null) {
                oplusMediaOutputBottomLayout2.setVisibility(0);
                return;
            }
            return;
        }
        OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout3 = this.bottomButton;
        if (oplusMediaOutputBottomLayout3 != null) {
            oplusMediaOutputBottomLayout3.setVisibility(8);
        }
    }

    public final void updateDevicesListLayout(boolean z) {
        FrameLayout frameLayout;
        COUIRecyclerView cOUIRecyclerView = this.devicesRecyclerView;
        if (cOUIRecyclerView == null || (frameLayout = this.volumeSeekBarParent) == null) {
            return;
        }
        boolean z2 = z && this.isVisibleVolumeSeekBar;
        boolean z3 = this.lastShowVolumeSeekBar != z2;
        int width = cOUIRecyclerView.getWidth();
        if (this.fullScreenView.isAttachedToWindow() && width > 0 && z3) {
            getManager().cancelTransition();
            getFadeTransition().addTargetProperty(new FadeTransition(frameLayout));
            getMoveTransition().addTargetProperty(new BoundsTransition(cOUIRecyclerView));
            if (z2) {
                getManager().addTransition(getFadeTransition(), 100L);
                getManager().addTransition(getMoveTransition());
            } else {
                getManager().addTransition(getFadeTransition());
                getManager().addTransition(getMoveTransition(), 100L);
            }
            SpringTransitionDelayManager manager = getManager();
            Set<SpringTransition> transitions = getManager().getTransitions();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(transitions, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : transitions) {
                linkedHashMap.put(obj, new Pair(Float.valueOf(0.0f), Float.valueOf(1.0f)));
            }
            manager.beginDelayedTransition(linkedHashMap);
        }
        frameLayout.setVisibility(z2 ? 0 : 8);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusMediaOutputSwitchingPage-->", "SystemUi--QuickSettings", TextFieldImplKt$$ExternalSyntheticOutline0.m("updateDevicesListLayout: inAudioSharing:", " isVisibleVolumeSeekBar:", " needShowVolumeSeekBar:", z, this.isVisibleVolumeSeekBar), z2);
        }
        this.lastShowVolumeSeekBar = z2;
    }

    public final void updateHeaderIconLayoutParams(View view) throws Resources.NotFoundException {
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            OplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1 oplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1 = new OplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1();
            oplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1.this$0 = this;
            oplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1.$dialogView$inlined = view;
            VarHandle.storeStoreFence();
            view.addOnLayoutChangeListener(oplusMediaOutputSwitchingPage$updateHeaderIconLayoutParams$$inlined$doOnLayout$1);
            return;
        }
        AppCompatImageView appCompatImageView = this.headerIcon;
        int height = appCompatImageView != null ? appCompatImageView.getHeight() : 0;
        TextView textView = this.headerTitle;
        int bottom = textView != null ? textView.getBottom() : 0;
        int height2 = view.getHeight();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.quick_qs_media_output_header_title_parent_margin_bottom);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(bottom, "OplusMediaOutputSwitchingPage-->", "SystemUi--QuickSettings", FloatList$$ExternalSyntheticOutline0.m("dialogViewHeight:", height2, height, " iconHeight:", " titleBottom:"));
        }
        if (height == 0 || bottom == 0 || height2 == 0) {
            updateHeaderIconLayoutParams(view);
            return;
        }
        int i = (height2 - bottom) - dimensionPixelSize;
        if (i < 0) {
            AppCompatImageView appCompatImageView2 = this.headerIcon;
            if (appCompatImageView2 != null) {
                ViewGroup.LayoutParams layoutParams = appCompatImageView2.getLayoutParams();
                if (layoutParams == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                int i2 = height + i;
                layoutParams.width = i2;
                layoutParams.height = i2;
                appCompatImageView2.setLayoutParams(layoutParams);
            }
            AppCompatImageView appCompatImageView3 = this.headerIcon;
            if (appCompatImageView3 != null) {
                appCompatImageView3.invalidateOutline();
            }
        }
    }

    public final void updateMediaLyric(int i) {
        TextView textView;
        TextView textView2;
        OplusMediaDataEx mediaDataEx;
        OplusMediaLyricData lyricData;
        TextView textView3;
        CharSequence text;
        TextView textView4;
        CharSequence text2;
        if (!getPageManager().isMediaDetailToMediaOutputAnimating || (textView3 = this.headerTitle) == null || (text = textView3.getText()) == null || text.length() <= 0 || (textView4 = this.headerSubtitle) == null || (text2 = textView4.getText()) == null || text2.length() <= 0) {
            MediaData mediaData = this.mediaData;
            if (mediaData != null && (mediaDataEx = mediaData.getMediaDataEx()) != null && (lyricData = mediaDataEx.getLyricData()) != null && lyricData.isEnabled(32)) {
                TextView textView5 = this.headerTitle;
                if (textView5 != null) {
                    textView5.setText(lyricData.getCurrentLyric(i));
                }
                TextView textView6 = this.headerSubtitle;
                if (textView6 != null) {
                    textView6.setText(lyricData.getSongInfo());
                    return;
                }
                return;
            }
            MediaData mediaData2 = this.mediaData;
            if (mediaData2 != null) {
                TextView textView7 = this.headerTitle;
                if (!Intrinsics.areEqual(textView7 != null ? textView7.getText() : null, mediaData2.getSong()) && (textView2 = this.headerTitle) != null) {
                    textView2.setText(mediaData2.getSong());
                }
                TextView textView8 = this.headerSubtitle;
                if (Intrinsics.areEqual(textView8 != null ? textView8.getText() : null, mediaData2.getArtist()) || (textView = this.headerSubtitle) == null) {
                    return;
                }
                textView.setText(mediaData2.getArtist());
            }
        }
    }
}
