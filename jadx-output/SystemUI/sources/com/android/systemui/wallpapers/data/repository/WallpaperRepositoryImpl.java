package com.android.systemui.wallpapers.data.repository;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperRepositoryImpl implements WallpaperRepository {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final StateFlow lockscreenWallpaperInfo;
    private View rootView;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final Flow selectedUser;
    private final StateFlow shouldSendFocalArea;
    private final Flow wallpaperChanged;
    private final StateFlow wallpaperInfo;
    private final WallpaperManager wallpaperManager;
    private final Flow wallpaperSupportsAmbientMode;
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(WallpaperRepositoryImpl.class).getSimpleName();
    public static final boolean DEBUG = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$getWallpaperInfo$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Companion companion = WallpaperRepositoryImpl.Companion;
            return new Pair((Unit) obj, (SelectedUserModel) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$getWallpaperInfo$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $which;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i, Continuation continuation) {
            super(2, continuation);
            this.$which = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = WallpaperRepositoryImpl.this.new AnonymousClass4(this.$which, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            SelectedUserModel selectedUserModel = (SelectedUserModel) pair.component2();
            WallpaperRepositoryImpl wallpaperRepositoryImpl = WallpaperRepositoryImpl.this;
            int i2 = this.$which;
            this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
            this.L$1 = SpillingKt.nullOutSpilledVariable(selectedUserModel);
            this.label = 1;
            Object objAccess$getWallpaper = WallpaperRepositoryImpl.access$getWallpaper(i2, selectedUserModel, wallpaperRepositoryImpl, this);
            return objAccess$getWallpaper == coroutine_suspended ? coroutine_suspended : objAccess$getWallpaper;
        }
    }

    public WallpaperRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, UserRepository userRepository, WallpaperManager wallpaperManager, Context context, SecureSettings secureSettings, ConfigurationInteractor configurationInteractor) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.wallpaperManager = wallpaperManager;
        this.context = context;
        this.secureSettings = secureSettings;
        this.wallpaperChanged = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.WALLPAPER_CHANGED"), UserHandle.ALL, 0, (String) null, 12), new WallpaperRepositoryImpl$wallpaperChanged$1(2, null));
        StateFlow selectedUser = userRepository.getSelectedUser();
        WallpaperRepositoryImpl$special$$inlined$filter$1 wallpaperRepositoryImpl$special$$inlined$filter$1 = new WallpaperRepositoryImpl$special$$inlined$filter$1();
        wallpaperRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        this.selectedUser = wallpaperRepositoryImpl$special$$inlined$filter$1;
        this.wallpaperInfo = getWallpaperInfo(1);
        this.lockscreenWallpaperInfo = getWallpaperInfo(2);
        SettingsProxyExt settingsProxyExt = SettingsProxyExt.INSTANCE;
        Flow flowCombine = FlowKt.combine(FlowKt.onStart(settingsProxyExt.observerFlow(secureSettings, -1, "doze_always_on_wallpaper_enabled"), new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$1(2, null)), FlowKt.onStart(settingsProxyExt.observerFlow(secureSettings, -1, "doze_always_on"), new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$2(2, null)), configurationInteractor.getOnAnyConfigurationChange(), WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5.INSTANCE);
        WallpaperRepositoryImpl$special$$inlined$map$1 wallpaperRepositoryImpl$special$$inlined$map$1 = new WallpaperRepositoryImpl$special$$inlined$map$1(0);
        wallpaperRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        wallpaperRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperSupportsAmbientMode = FlowKt.flowOn(wallpaperRepositoryImpl$special$$inlined$map$1, coroutineDispatcher);
        StateFlow lockscreenWallpaperInfo = getLockscreenWallpaperInfo();
        WallpaperRepositoryImpl$special$$inlined$map$1 wallpaperRepositoryImpl$special$$inlined$map$12 = new WallpaperRepositoryImpl$special$$inlined$map$1(1);
        wallpaperRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = lockscreenWallpaperInfo;
        wallpaperRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.shouldSendFocalArea = FlowKt.stateIn(wallpaperRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.TRUE);
    }

    public static final boolean access$configEnabled(WallpaperRepositoryImpl wallpaperRepositoryImpl) throws Resources.NotFoundException {
        int integer = wallpaperRepositoryImpl.context.getResources().getInteger(R.integer.config_dozeSupportsAodWallpaperOverride);
        Boolean bool = integer != 0 ? integer != 1 ? null : Boolean.TRUE : Boolean.FALSE;
        return bool != null ? bool.booleanValue() : wallpaperRepositoryImpl.context.getResources().getBoolean(android.R.bool.config_enableFusedLocationOverlay);
    }

    public static final Object access$getWallpaper(int i, SelectedUserModel selectedUserModel, WallpaperRepositoryImpl wallpaperRepositoryImpl, Continuation continuation) {
        return BuildersKt.withContext(wallpaperRepositoryImpl.bgDispatcher, new WallpaperRepositoryImpl$getWallpaper$2(i, selectedUserModel, wallpaperRepositoryImpl, null), continuation);
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public StateFlow getLockscreenWallpaperInfo() {
        return this.lockscreenWallpaperInfo;
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public View getRootView() {
        return this.rootView;
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public StateFlow getShouldSendFocalArea() {
        return this.shouldSendFocalArea;
    }

    public final StateFlow getWallpaperInfo(int i) {
        return !this.wallpaperManager.isWallpaperSupported() ? FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(null)) : FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(FlowKt.combine(this.wallpaperChanged, this.selectedUser, AnonymousClass3.INSTANCE), new AnonymousClass4(i, null)), this.scope, SharingStarted.Companion.getEagerly(), null);
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public Flow getWallpaperSupportsAmbientMode() {
        return this.wallpaperSupportsAmbientMode;
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public void sendLockScreenLayoutChangeCommand(RectF rectF) {
        if (DEBUG) {
            Log.d(TAG, "sendLockScreenLayoutChangeCommand " + rectF);
        }
        WallpaperManager wallpaperManager = this.wallpaperManager;
        View rootView = getRootView();
        IBinder windowToken = rootView != null ? rootView.getWindowToken() : null;
        Bundle bundle = new Bundle();
        bundle.putFloat("wallpaperFocalAreaLeft", rectF.left);
        bundle.putFloat("wallpaperFocalAreaRight", rectF.right);
        bundle.putFloat("wallpaperFocalAreaTop", rectF.top);
        bundle.putFloat("wallpaperFocalAreaBottom", rectF.bottom);
        wallpaperManager.sendWallpaperCommand(windowToken, "android.wallpaper.lockscreen_layout_changed", 0, 0, 0, bundle);
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public void sendTapCommand(PointF pointF) {
        if (DEBUG) {
            Log.d(TAG, "sendTapCommand " + pointF);
        }
        WallpaperManager wallpaperManager = this.wallpaperManager;
        View rootView = getRootView();
        wallpaperManager.sendWallpaperCommand(rootView != null ? rootView.getWindowToken() : null, "android.wallpaper.lockscreen_tap", (int) pointF.x, (int) pointF.y, 0, new Bundle());
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public void setRootView(View view) {
        this.rootView = view;
    }

    @Override // com.android.systemui.wallpapers.data.repository.WallpaperRepository
    public StateFlow getWallpaperInfo() {
        return this.wallpaperInfo;
    }
}
