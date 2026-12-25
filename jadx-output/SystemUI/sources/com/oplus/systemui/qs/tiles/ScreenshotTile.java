package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.Action;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.screenshot.OplusLongshotUtils;
import com.oplus.screenshot.OplusScreenshotManager;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.cache.BinderCacheManager;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.CommonLog;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenshotTile extends QSTileImpl {
    private static final String ACTION_SETTING = "oplus.intent.action.SCREENSHOT_SETTINGS";
    private static final String APP_ID = "20088";
    private static final String END_TIME = "endTime";
    private static final String EVENT_ID = "screenshot_performance";
    private static final String LOG_TAG = "QuickPanelScreenshotTile";
    private static final String QUICK_PANEL_SOURCE = "systemQuickTileScreenshotOut";
    private static final String QUICK_PANEL_SOURCE_AREA = "systemQuickTileArea";
    private static final String QUICK_PANEL_SOURCE_LONG = "systemQuickTileLongshot";
    private static final String QUICK_PANEL_SOURCE_SECOND = "systemQuickTileScreenshotIn";
    private static final String RELATION_ID = "RelationId";
    private static final String SCREENSHOT_DESC = "screenshotDesc";
    private static final String SCREENSHOT_PACKAGE_NAME = "com.oplus.screenshot";
    private static final String SCREENSHOT_RELATION_ID = "screenshot_relation_id";
    private static final String SCREENSHOT_SETTING_START_KEY = "startSource";
    private static final String SCREENSHOT_SETTING_START_LONG_CLICK = "qsLongClick";
    private static final String SCREENSHOT_SETTING_START_MORE_CLICK = "startSource";
    private static final String SCREENSHOT_START_TIME = "screenshot_start_time";
    private static final String START_TIME = "startTime";
    private static final String SUPPORT_META_DATA = "quickTileSupportLong";
    public static final String TILE_SPEC = "screenshot";
    private final BinderCacheManager binderCacheManager;
    private final OplusScreenshotDetailAdapter detailAdapter;
    private final OplusQSDetailInteractor detailInteractor;
    private final KeyguardRepository keyguardRepository;
    private final PanelInteractor panelInteractor;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final OplusSeparateQSManager separateQSManager;
    private final StatusBarStateController statusBarStateController;
    public static final Companion Companion = new Companion();
    private static final int[] itemRes = {R.string.state_button_screenshot, R.string.state_button_longshot, R.string.state_button_partial_screenshot};
    private static final int[] itemIconRes = {R.drawable.status_bar_qs_screenshot_in_active, R.drawable.status_bar_qs_scroll_screenshot_active, R.drawable.status_bar_qs_partial_screenshot_active};
    private static final int[] itemIconResNight = {R.drawable.status_bar_qs_screenshot_in_active_night, R.drawable.status_bar_qs_scroll_screenshot_active_night, R.drawable.status_bar_qs_partial_screenshot_active_night};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OplusScreenshotDetailAdapter implements DetailAdapter {
        private final Handler clickHandler;
        private final Context mainContext;

        public OplusScreenshotDetailAdapter(Context context, Handler handler) {
            this.mainContext = context;
            this.clickHandler = handler;
        }

        public static final void access$onItemClick(OplusScreenshotDetailAdapter oplusScreenshotDetailAdapter, int i) {
            ScreenshotTile screenshotTile = ScreenshotTile.this;
            long jUptimeMillis = SystemClock.uptimeMillis();
            String strReplace = StringsKt__StringsJVMKt.replace(UUID.randomUUID().toString(), "-", "", false);
            int i2 = ScreenshotTile.itemRes[i];
            if (i2 == R.string.state_button_screenshot) {
                screenshotTile.collapseBeforeScreenshot();
                oplusScreenshotDetailAdapter.clickHandler.postDelayed(new ScreenShotRunnable(ScreenshotTile.QUICK_PANEL_SOURCE_SECOND, oplusScreenshotDetailAdapter.mainContext, jUptimeMillis, strReplace), 750L);
            } else if (i2 == R.string.state_button_longshot) {
                screenshotTile.collapseBeforeScreenshot();
                oplusScreenshotDetailAdapter.clickHandler.postDelayed(new ScreenShotRunnable(ScreenshotTile.QUICK_PANEL_SOURCE_LONG, oplusScreenshotDetailAdapter.mainContext, jUptimeMillis, strReplace), 750L);
            } else if (i2 == R.string.state_button_partial_screenshot) {
                screenshotTile.collapseBeforeScreenshot();
                oplusScreenshotDetailAdapter.clickHandler.postDelayed(new ScreenShotRunnable(ScreenshotTile.QUICK_PANEL_SOURCE_AREA, oplusScreenshotDetailAdapter.mainContext, jUptimeMillis, strReplace), 750L);
            }
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            if (oplusQSDetailItemsConvertOrInflate == null) {
                return null;
            }
            oplusQSDetailItemsConvertOrInflate.setTagSuffix(ScreenshotTile.TILE_SPEC);
            oplusQSDetailItemsConvertOrInflate.setTag(ScreenshotTile.TILE_SPEC);
            final boolean zIsDarkTheme = ScreenshotTile.this.detailInteractor.isDarkTheme();
            int length = ScreenshotTile.itemRes.length;
            ArrayList arrayList = new ArrayList();
            for (final int i = 0; i < length; i++) {
                OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
                item.icon = new QSTile.Icon() { // from class: com.oplus.systemui.qs.tiles.ScreenshotTile$OplusScreenshotDetailAdapter$updateItem$1$1
                    @Override // com.android.systemui.plugins.qs.QSTile.Icon
                    public final Drawable getDrawable(Context context2) {
                        boolean z2 = zIsDarkTheme;
                        int i2 = i;
                        return z2 ? AppCompatResources.getDrawable(context2, ScreenshotTile.itemIconResNight[i2]) : AppCompatResources.getDrawable(context2, ScreenshotTile.itemIconRes[i2]);
                    }
                };
                item.line1 = context.getString(ScreenshotTile.itemRes[i]);
                item.viewType = 10;
                arrayList.add(item);
            }
            oplusQSDetailItemsConvertOrInflate.setListItems(0, arrayList, false);
            ScreenshotTile$OplusScreenshotDetailAdapter$updateItem$2 screenshotTile$OplusScreenshotDetailAdapter$updateItem$2 = new ScreenshotTile$OplusScreenshotDetailAdapter$updateItem$2();
            screenshotTile$OplusScreenshotDetailAdapter$updateItem$2.this$0 = this;
            screenshotTile$OplusScreenshotDetailAdapter$updateItem$2.$list = arrayList;
            VarHandle.storeStoreFence();
            oplusQSDetailItemsConvertOrInflate.setCallback(screenshotTile$OplusScreenshotDetailAdapter$updateItem$2);
            return oplusQSDetailItemsConvertOrInflate;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            Intent intent = new Intent();
            intent.setAction(ScreenshotTile.ACTION_SETTING);
            intent.putExtra("startSource", "startSource");
            intent.setPackage(ScreenshotTile.SCREENSHOT_PACKAGE_NAME);
            return intent;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return ScreenshotTile.TILE_SPEC;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.mainContext.getString(R.string.state_button_screenshot);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(this.mainContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ScreenShotRunnable implements Runnable {
        private final Context context;
        private final String relationId;
        private final String screenshotSource;
        public final long startTime;

        public ScreenShotRunnable(String str, Context context, long j, String str2) {
            this.screenshotSource = str;
            this.context = context;
            this.startTime = j;
            this.relationId = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            String str = this.screenshotSource;
            OplusScreenshotManager screenshotManager = OplusLongshotUtils.getScreenshotManager(this.context);
            if (screenshotManager != null) {
                Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("screenshot_source", str);
                bundleM.putString(ScreenshotTile.SCREENSHOT_RELATION_ID, this.relationId);
                bundleM.putLong(ScreenshotTile.SCREENSHOT_START_TIME, this.startTime);
                bundleM.putBoolean("statusbar_visible", false);
                bundleM.putBoolean("navigationbar_visible", false);
                bundleM.putBoolean("global_action_visible", false);
                bundleM.putBoolean("screenshot_orientation", this.context.getResources().getConfiguration().orientation == 2);
                screenshotManager.takeScreenshot(bundleM);
                CommonLog.Companion.normal(ScreenshotTile.LOG_TAG, "takeScreenshot", Action.LIFE_CIRCLE_VALUE_START);
            } else {
                CommonLog.Companion.normal(ScreenshotTile.LOG_TAG, "takeScreenshot", "failed");
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            Context context = this.context;
            String str2 = this.relationId;
            long j = this.startTime;
            HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(ScreenshotTile.RELATION_ID, str2, ScreenshotTile.SCREENSHOT_DESC, str);
            mapM.put("startTime", String.valueOf(j));
            mapM.put("endTime", String.valueOf(jUptimeMillis));
            try {
                OplusTrackProxyUtil.onCommon(context, ScreenshotTile.APP_ID, ScreenshotTile.APP_ID, ScreenshotTile.EVENT_ID, mapM);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                CommonLog.Companion.normal(ScreenshotTile.LOG_TAG, "takeScreenshot", "ERROR" + thM10818exceptionOrNullimpl);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.ScreenshotTile$collapseBeforeScreenshot$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ScreenshotTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusSeparateQSManager.collapseQSPanel$default(this.this$0.separateQSManager, true, true, false, null, 12);
        }
    }

    public ScreenshotTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardRepository keyguardRepository, PanelInteractor panelInteractor, OplusQSDetailInteractor.Factory factory, OplusSeparateQSManager oplusSeparateQSManager, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, BinderCacheManager binderCacheManager) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.statusBarStateController = statusBarStateController;
        this.keyguardRepository = keyguardRepository;
        this.panelInteractor = panelInteractor;
        this.separateQSManager = oplusSeparateQSManager;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.binderCacheManager = binderCacheManager;
        OplusScreenshotDetailAdapter oplusScreenshotDetailAdapter = new OplusScreenshotDetailAdapter(this.mContext, this.mClickHandler);
        this.detailAdapter = oplusScreenshotDetailAdapter;
        this.detailInteractor = factory.create(oplusScreenshotDetailAdapter);
    }

    public final void collapseBeforeScreenshot() {
        if (this.statusBarStateController.getState() != 1) {
            ((PanelInteractorImpl) this.panelInteractor).forceCollapsePanels();
        } else if (((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
            Message messageObtain = Message.obtain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUiHandler.executeOrSendMessage(messageObtain.setCallback(anonymousClass1));
        } else {
            ((PanelInteractorImpl) this.panelInteractor).animateCollapseQs();
        }
        this.detailInteractor.dismiss(true);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_screenshot_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intent = new Intent();
        intent.setAction(ACTION_SETTING);
        intent.putExtra("startSource", SCREENSHOT_SETTING_START_LONG_CLICK);
        intent.setPackage(SCREENSHOT_PACKAGE_NAME);
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_screenshot);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        String strReplace = StringsKt__StringsJVMKt.replace(UUID.randomUUID().toString(), "-", "", false);
        collapseBeforeScreenshot();
        this.separateQSManager.setScreenShotClick();
        this.mClickHandler.postDelayed(new ScreenShotRunnable(QUICK_PANEL_SOURCE, this.mContext, jUptimeMillis, strReplace), 650L);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        this.detailInteractor.show(expandable != null ? expandable.getView() : null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        Bundle bundle;
        booleanState.label = this.mContext.getString(R.string.state_button_screenshot);
        booleanState.value = true;
        ApplicationInfo applicationInfoCache = this.binderCacheManager.getApplicationInfoCache(SCREENSHOT_PACKAGE_NAME, false);
        booleanState.dualTarget = (applicationInfoCache == null || (bundle = applicationInfoCache.metaData) == null) ? false : bundle.getBoolean(SUPPORT_META_DATA, false);
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_screenshot_inactive);
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_screenshot);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.state = 1;
        if (CustomizeFeatureOption.getForbidRecordScreenState()) {
            booleanState.state = 0;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_screenshot_disable);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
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
}
