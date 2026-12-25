package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.settings.SystemSettings;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.cache.BinderCacheManager;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.qs.base.BaseBinderCacheManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecorderTile extends QSTileImpl {
    private static final String ACTION_SETTING = "oplus.intent.action.SCREENRECORDER_SETTINGS";
    private static final String AREA_RECORD_META_DATA = "useSystemUiRecordTile";
    private static final String ENTRANCE_ACTIVITY_CLASS_NAME = "com.oplus.screenrecorder.MainActivity";
    private static final String ENTRANCE_SERVICE_CLASS_NAME = "com.oplus.screenrecorder.RecorderService";
    private static final String FORBCAP_SCREEN_ENABLE_PROPERTY_KEY = "persist.sys.oplus.customize.forbcap";
    private static final String PROVIDER_CALL_METHOD_GET_CDD_NOT_SHOW = "getCddNotShow";
    private static final String PROVIDER_CALL_METHOD_IS_RUNNING = "isRunning";
    private static final String PROVIDER_CALL_METHOD_STOP = "stopScreenRecord";
    private static final String RECORD_TILE_SERVICE_STATE_KEY = "record_tile_service_state";
    private static final String SCREENRECORDER_PACKAGE_NAME = "com.oplus.screenrecorder";
    private static final String SCREENRECORD_ENTRANCE_KEY = "recorder_entrance";
    private static final String SCREENRECORD_ENTRANCE_VALUE = "SystemUIControl";
    private static final String SCREENRECORD_USE_AREA_RECORD_KEY = "use_area_record";
    private static final String SUPPORT_META_DATA = "isSupportAreaRecorder";
    public static final String TILE_SPEC = "screenrecord";
    private static Boolean useSysRecordTile;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BinderCacheManager binderCacheManager;
    private final OplusScreenRecordDetailAdapter detailAdapter;
    private final OplusQSDetailInteractor detailInteractor;
    private final Lazy isSupportAreaRecord$delegate;
    private final KeyguardRepository keyguardRepository;
    private final PanelInteractor panelInteractor;
    private final SystemSettings systemSettings;
    private final ScreenRecorderTile$userSettingObserver$1 userSettingObserver;
    public static final Companion Companion = new Companion();
    private static final int[] itemRes = {R.string.quick_settings_screen_record_label_oplus, R.string.quick_settings_screen_record_area};
    private static final int[] itemIconRes = {R.drawable.status_bar_qs_screenrecord_full_record, R.drawable.status_bar_qs_screenrecord_area_record};
    private static final int[] itemIconResNight = {R.drawable.status_bar_qs_screenrecord_full_record_dark, R.drawable.status_bar_qs_screenrecord_area_record_dark};
    private static final String PROVIDER_SCREEN_RECORDER_RUNNING_STATE = "content://com.oplus.screenrecorder.CommandRecorderProvider/call";
    private static final Uri commandRecordUri = Uri.parse(PROVIDER_SCREEN_RECORDER_RUNNING_STATE);
    private static final Lazy stopRecordBundle$delegate = LazyKt__LazyJVMKt.lazy(new ScreenRecorderTile$$ExternalSyntheticLambda1());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle getStopRecordBundle() {
            return (Bundle) ScreenRecorderTile.stopRecordBundle$delegate.getValue();
        }

        public static boolean useSysRecordTile() {
            Bundle bundle;
            QSFeatureOption.INSTANCE.getClass();
            if (QSFeatureOption.isSupportAreaRecord) {
                if (ScreenRecorderTile.useSysRecordTile == null) {
                    BaseBinderCacheManager baseBinderCacheManager = (BaseBinderCacheManager) DependencyEx.sDependency.getDependency(BaseBinderCacheManager.class);
                    ApplicationInfo applicationInfoCache = baseBinderCacheManager != null ? baseBinderCacheManager.getApplicationInfoCache(ScreenRecorderTile.SCREENRECORDER_PACKAGE_NAME, false) : null;
                    ScreenRecorderTile.useSysRecordTile = (applicationInfoCache == null || (bundle = applicationInfoCache.metaData) == null) ? Boolean.FALSE : Boolean.valueOf(bundle.getBoolean(ScreenRecorderTile.AREA_RECORD_META_DATA, false));
                }
                Boolean bool = ScreenRecorderTile.useSysRecordTile;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OplusScreenRecordDetailAdapter implements DetailAdapter {
        public /* synthetic */ ScreenRecorderTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            ScreenRecorderTile screenRecorderTile = this.this$0;
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            if (oplusQSDetailItemsConvertOrInflate == null) {
                return null;
            }
            oplusQSDetailItemsConvertOrInflate.setTagSuffix(ScreenRecorderTile.TILE_SPEC);
            oplusQSDetailItemsConvertOrInflate.setTag(ScreenRecorderTile.TILE_SPEC);
            final boolean zIsDarkTheme = screenRecorderTile.detailInteractor.isDarkTheme();
            int length = ScreenRecorderTile.itemRes.length;
            ArrayList arrayList = new ArrayList();
            for (final int i = 0; i < length; i++) {
                OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
                item.icon = new QSTile.Icon() { // from class: com.oplus.systemui.qs.tiles.ScreenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$1$1
                    @Override // com.android.systemui.plugins.qs.QSTile.Icon
                    public final Drawable getDrawable(Context context2) {
                        if (context2 == null) {
                            return null;
                        }
                        boolean z2 = zIsDarkTheme;
                        int i2 = i;
                        return AppCompatResources.getDrawable(context2, z2 ? ScreenRecorderTile.itemIconResNight[i2] : ScreenRecorderTile.itemIconRes[i2]);
                    }
                };
                item.line1 = context.getString(ScreenRecorderTile.itemRes[i]);
                item.viewType = 10;
                arrayList.add(item);
            }
            oplusQSDetailItemsConvertOrInflate.setListItems(0, arrayList, false);
            ScreenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2 screenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2 = new ScreenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2();
            screenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2.$list = arrayList;
            screenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2.this$0 = screenRecorderTile;
            VarHandle.storeStoreFence();
            oplusQSDetailItemsConvertOrInflate.setCallback(screenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2);
            return oplusQSDetailItemsConvertOrInflate;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            Intent intent = new Intent();
            intent.setAction(ScreenRecorderTile.ACTION_SETTING);
            intent.setPackage(ScreenRecorderTile.SCREENRECORDER_PACKAGE_NAME);
            return intent;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return ScreenRecorderTile.TILE_SPEC;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            ScreenRecorderTile screenRecorderTile = this.this$0;
            Companion companion = ScreenRecorderTile.Companion;
            return screenRecorderTile.mContext.getString(R.string.quick_settings_screen_record_label_oplus);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            ScreenRecorderTile screenRecorderTile = this.this$0;
            Companion companion = ScreenRecorderTile.Companion;
            return DeviceUtil.isLandscape(screenRecorderTile.mContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.ScreenRecorderTile$handleInitialize$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.tiles.ScreenRecorderTile$handleInitialize$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ScreenRecorderTile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenRecorderTile screenRecorderTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenRecorderTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                Flow[] flowArr = {this.this$0.keyguardRepository.isKeyguardShowing()};
                ScreenRecorderTile screenRecorderTile = this.this$0;
                ScreenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1 screenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1 = new ScreenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1();
                screenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1.$flows$inlined = flowArr;
                screenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1.this$0 = screenRecorderTile;
                VarHandle.storeStoreFence();
                FlowKt.launchIn(screenRecorderTile$handleInitialize$2$1$invokeSuspend$$inlined$combine$1, coroutineScope);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecorderTile.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = ScreenRecorderTile.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ScreenRecorderTile.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutine_suspended) {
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

    public static boolean $r8$lambda$H_AkCXjCRjQqBAzRgKyXool5u8U(ScreenRecorderTile screenRecorderTile) {
        ApplicationInfo applicationInfoCache;
        Bundle bundle;
        QSFeatureOption.INSTANCE.getClass();
        if (!QSFeatureOption.isSupportAreaRecord || (applicationInfoCache = screenRecorderTile.binderCacheManager.getApplicationInfoCache(SCREENRECORDER_PACKAGE_NAME, false)) == null || (bundle = applicationInfoCache.metaData) == null) {
            return false;
        }
        return bundle.getBoolean(SUPPORT_META_DATA, false);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.systemui.qs.tiles.ScreenRecorderTile$userSettingObserver$1] */
    public ScreenRecorderTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardRepository keyguardRepository, PanelInteractor panelInteractor, OplusQSDetailInteractor.Factory factory, BinderCacheManager binderCacheManager, final SystemSettings systemSettings, CoroutineDispatcher coroutineDispatcher) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.keyguardRepository = keyguardRepository;
        this.panelInteractor = panelInteractor;
        this.binderCacheManager = binderCacheManager;
        this.systemSettings = systemSettings;
        this.backgroundDispatcher = coroutineDispatcher;
        ScreenRecorderTile$$ExternalSyntheticLambda0 screenRecorderTile$$ExternalSyntheticLambda0 = new ScreenRecorderTile$$ExternalSyntheticLambda0();
        screenRecorderTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isSupportAreaRecord$delegate = LazyKt__LazyJVMKt.lazy(screenRecorderTile$$ExternalSyntheticLambda0);
        OplusScreenRecordDetailAdapter oplusScreenRecordDetailAdapter = new OplusScreenRecordDetailAdapter();
        oplusScreenRecordDetailAdapter.this$0 = this;
        VarHandle.storeStoreFence();
        this.detailAdapter = oplusScreenRecordDetailAdapter;
        this.detailInteractor = factory.create(oplusScreenRecordDetailAdapter);
        final QSTileImpl.H h = this.mHandler;
        final int userId = qSHost.getUserId();
        this.userSettingObserver = new UserSettingObserver(systemSettings, h, userId) { // from class: com.oplus.systemui.qs.tiles.ScreenRecorderTile$userSettingObserver$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                ScreenRecorderTile screenRecorderTile = this.this$0;
                ScreenRecorderTile.Companion companion = ScreenRecorderTile.Companion;
                String str = screenRecorderTile.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(i, "handleValueChanged value:", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR));
                }
                this.this$0.refreshState(null);
            }
        };
    }

    private final boolean getCddNotShow() {
        Object objM10817constructorimpl;
        try {
            Bundle bundleCall = getHost().getUserContext().getContentResolver().call(commandRecordUri, PROVIDER_CALL_METHOD_GET_CDD_NOT_SHOW, (String) null, new Bundle());
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(bundleCall != null ? bundleCall.getBoolean(PROVIDER_CALL_METHOD_GET_CDD_NOT_SHOW, false) : false));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("getCddNotShow err:" + thM10818exceptionOrNullimpl.getMessage());
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
        }
        boolean z = objM10817constructorimpl instanceof Result.Failure;
        if (!z) {
            boolean zBooleanValue = ((Boolean) objM10817constructorimpl).booleanValue();
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                AodClockLayout$3$$ExternalSyntheticOutline0.m("getCddNotShow:", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR), zBooleanValue);
            }
        }
        Boolean bool = Boolean.FALSE;
        if (z) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_screenrecord_full_record);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intent = new Intent();
        intent.setAction(ACTION_SETTING);
        intent.setPackage(SCREENRECORDER_PACKAGE_NAME);
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_screen_record_label_oplus);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        if (screenRecordDisabled()) {
            LogUtil.w$default(LogUtil.TAG_QS, this.TAG, "handleClick locked", null, 8);
            return;
        }
        try {
            Bundle bundleCall = getHost().getUserContext().getContentResolver().call(commandRecordUri, PROVIDER_CALL_METHOD_IS_RUNNING, (String) null, new Bundle());
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(bundleCall != null ? bundleCall.getBoolean(PROVIDER_CALL_METHOD_IS_RUNNING, false) : false));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("screenRecorderIsRunning err:" + thM10818exceptionOrNullimpl.getMessage());
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
        }
        boolean z = objM10817constructorimpl instanceof Result.Failure;
        if (!z) {
            boolean zBooleanValue = ((Boolean) objM10817constructorimpl).booleanValue();
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                AodClockLayout$3$$ExternalSyntheticOutline0.m("screenRecorderIsRunning isRunning:", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR), zBooleanValue);
            }
        }
        Boolean bool = Boolean.FALSE;
        if (z) {
            objM10817constructorimpl = bool;
        }
        if (!((Boolean) objM10817constructorimpl).booleanValue()) {
            startRecording(false);
            return;
        }
        ((PanelInteractorImpl) this.panelInteractor).forceCollapsePanels();
        this.detailInteractor.dismiss(true);
        try {
            objM10817constructorimpl2 = Result.m10817constructorimpl(getHost().getUserContext().getContentResolver().call(commandRecordUri, PROVIDER_CALL_METHOD_STOP, (String) null, Companion.getStopRecordBundle()));
        } catch (Throwable th2) {
            objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
        if (thM10818exceptionOrNullimpl2 != null) {
            LogUtil.e$default(LogUtil.TAG_QS, this.TAG, FileProvider$$ExternalSyntheticOutline0.m("stopScreenRecorder err:", thM10818exceptionOrNullimpl2.getMessage()), null, 8);
        }
        if (objM10817constructorimpl2 instanceof Result.Failure) {
            return;
        }
        String str3 = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str3, "-->stopScreenRecorder success", "SystemUi--QuickSettings");
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->handleDestroy", "SystemUi--QuickSettings");
        }
        super.handleDestroy();
        setListening(false);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->handleInitialize", "SystemUi--QuickSettings");
        }
        setListening(true);
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), this.backgroundDispatcher, null, new AnonymousClass2(null), 2);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        if (screenRecordDisabled()) {
            return;
        }
        super.handleLongClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        if (screenRecordDisabled()) {
            LogUtil.w$default(LogUtil.TAG_QS, this.TAG, "handleSecondaryClick locked", null, 8);
        } else {
            this.detailInteractor.show(expandable != null ? expandable.getView() : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013c  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleUpdateState(com.android.systemui.plugins.qs.QSTile.BooleanState r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.ScreenRecorderTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$BooleanState, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        super.handleUserSwitch(i);
        setUserId(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        Companion.getClass();
        return Companion.useSysRecordTile();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_RED_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void preloadForSecondaryClick(Expandable expandable) {
        this.detailInteractor.prepareDetailView();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void releasePreloadedForSecondaryClick(Expandable expandable) {
        this.detailInteractor.releaseDetailView();
    }

    public final boolean screenRecordDisabled() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(Boolean.parseBoolean(OplusDevicepolicyManager.getInstance().getData(FORBCAP_SCREEN_ENABLE_PROPERTY_KEY, 1))));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_QS, this.TAG, FileProvider$$ExternalSyntheticOutline0.m("isForbid err:", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        if (((Boolean) objM10817constructorimpl).booleanValue()) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->screenRecordDisabled disableScreenRecorder", "SystemUi--QuickSettings");
            }
        } else {
            if (!((KeyguardRepositoryImpl) this.keyguardRepository).m5959isKeyguardShowing()) {
                return false;
            }
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->screenRecordDisabled locked", "SystemUi--QuickSettings");
            }
        }
        return true;
    }

    public final void startRecording(boolean z) {
        Object objM10817constructorimpl;
        Object objStartForegroundService;
        try {
            boolean cddNotShow = getCddNotShow();
            Intent intent = new Intent();
            if (cddNotShow) {
                intent.setClassName(SCREENRECORDER_PACKAGE_NAME, ENTRANCE_SERVICE_CLASS_NAME);
            } else {
                intent.setClassName(SCREENRECORDER_PACKAGE_NAME, ENTRANCE_ACTIVITY_CLASS_NAME);
                intent.setFlags(268435456);
            }
            intent.putExtra(SCREENRECORD_ENTRANCE_KEY, SCREENRECORD_ENTRANCE_VALUE);
            intent.putExtra(SCREENRECORD_USE_AREA_RECORD_KEY, z);
            if (cddNotShow) {
                ((PanelInteractorImpl) this.panelInteractor).forceCollapsePanels();
                this.detailInteractor.dismiss(true);
                objStartForegroundService = getHost().getUserContext().startForegroundService(intent);
            } else {
                this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
                objStartForegroundService = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(objStartForegroundService);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_QS, this.TAG, FileProvider$$ExternalSyntheticOutline0.m("startRecording err:", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }
}
