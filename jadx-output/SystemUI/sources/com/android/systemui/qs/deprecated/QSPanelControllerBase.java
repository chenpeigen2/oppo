package com.android.systemui.qs.deprecated;

import android.content.res.Configuration;
import android.metrics.LogMaker;
import android.view.View;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.personality.OnPersonalityChangeListener;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.ViewController;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.tileex.QSTileExImpl;
import com.oplus.systemui.qs.tileimpl.OplusQSHighlightTileViewImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class QSPanelControllerBase extends ViewController implements Dumpable {
    public String mCachedSpecs;
    public final AnonymousClass1 mConfigurationListener;
    public boolean mDestroyed;
    public final DumpManager mDumpManager;
    public final QSHost mHost;
    public boolean mLastListening;
    public int mLastOrientation;
    public int mLastScreenLayout;
    public final MetricsLogger mMetricsLogger;

    @VisibleForTesting
    @Deprecated
    protected final QSPanel.OnConfigurationChangedListener mOnConfigurationChangedListener;
    public final AnonymousClass2 mPersonalityChangeListener;
    public final QSPanelControllerBase$$ExternalSyntheticLambda0 mQSHostCallback;
    public final QSLogger mQSLogger;
    public final IQSCustomizerController mQsCustomizerController;
    public final QSTileExImpl mQsTileEx;
    public final ArrayList mRecords;
    public boolean mShouldUseSplitNotificationShade;
    public final SplitShadeStateController mSplitShadeStateController;
    public final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.QSPanelControllerBase$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ QSPanelControllerBase this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            QSPanelControllerBase qSPanelControllerBase = this.this$0;
            boolean z = qSPanelControllerBase.mShouldUseSplitNotificationShade;
            int i = qSPanelControllerBase.mLastOrientation;
            int i2 = qSPanelControllerBase.mLastScreenLayout;
            boolean zShouldUseSplitNotificationShade = qSPanelControllerBase.mSplitShadeStateController.shouldUseSplitNotificationShade(qSPanelControllerBase.getResources());
            qSPanelControllerBase.mShouldUseSplitNotificationShade = zShouldUseSplitNotificationShade;
            int i3 = configuration.orientation;
            qSPanelControllerBase.mLastOrientation = i3;
            int i4 = configuration.screenLayout;
            qSPanelControllerBase.mLastScreenLayout = i4;
            qSPanelControllerBase.mQSLogger.logOnConfigurationChanged(i, i3, z, zShouldUseSplitNotificationShade, i2, i4, ((QSPanel) qSPanelControllerBase.mView).getDumpableTag());
            qSPanelControllerBase.onConfigurationChanged();
            boolean z2 = qSPanelControllerBase.mShouldUseSplitNotificationShade;
            if (z != z2) {
                qSPanelControllerBase.onSplitShadeChanged(z2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.QSPanelControllerBase$2, reason: invalid class name */
    public final class AnonymousClass2 implements OnPersonalityChangeListener {
        public /* synthetic */ QSPanelControllerBase this$0;

        @Override // com.android.systemui.qs.personality.OnPersonalityChangeListener
        public final void onShapeChanged(int i) {
            this.this$0.mRecords.forEach(new QSPanelControllerBase$2$$ExternalSyntheticLambda0());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TileRecord {
        public QSPanel.AnonymousClass1 callback;
        public QSTile tile;
        public QSTileView tileView;
    }

    public QSPanelControllerBase(QSPanel qSPanel, QSHost qSHost, IQSCustomizerController iQSCustomizerController, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, QSLogger qSLogger, DumpManager dumpManager, SplitShadeStateController splitShadeStateController, QSTileExImpl qSTileExImpl) {
        super(qSPanel);
        this.mRecords = new ArrayList();
        this.mCachedSpecs = "";
        QSPanelControllerBase$$ExternalSyntheticLambda0 qSPanelControllerBase$$ExternalSyntheticLambda0 = new QSPanelControllerBase$$ExternalSyntheticLambda0();
        qSPanelControllerBase$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQSHostCallback = qSPanelControllerBase$$ExternalSyntheticLambda0;
        this.mDestroyed = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        QSPanelControllerBase$$ExternalSyntheticLambda1 qSPanelControllerBase$$ExternalSyntheticLambda1 = new QSPanelControllerBase$$ExternalSyntheticLambda1();
        qSPanelControllerBase$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnConfigurationChangedListener = qSPanelControllerBase$$ExternalSyntheticLambda1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPersonalityChangeListener = anonymousClass2;
        this.mHost = qSHost;
        this.mQsCustomizerController = iQSCustomizerController;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mQSLogger = qSLogger;
        this.mDumpManager = dumpManager;
        this.mSplitShadeStateController = splitShadeStateController;
        this.mShouldUseSplitNotificationShade = splitShadeStateController.shouldUseSplitNotificationShade(getResources());
        this.mQsTileEx = qSTileExImpl;
    }

    private String getTilesSpecs() {
        return (String) this.mRecords.stream().map(new QSPanelControllerBase$$ExternalSyntheticLambda2()).collect(Collectors.joining(","));
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        this.mHost.removeCallback(this.mQSHostCallback);
        this.mDestroyed = true;
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            tileRecord.tile.removeCallback(tileRecord.callback);
            QSPanel.QSTileLayout qSTileLayout = ((QSPanel) this.mView).mTileLayout;
            if (qSTileLayout != null) {
                qSTileLayout.removeTile(tileRecord);
            }
        }
        this.mRecords.clear();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(getClass().getSimpleName().concat(UserA11yQsShortcutsRepository.SETTING_SEPARATOR));
        printWriter.println("  Tile records:");
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            if (tileRecord.tile instanceof Dumpable) {
                printWriter.print("    ");
                ((Dumpable) tileRecord.tile).dump(printWriter, strArr);
                printWriter.print("    ");
                printWriter.println(tileRecord.tileView.toString());
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mShouldUseSplitNotificationShade: "), this.mShouldUseSplitNotificationShade, printWriter);
        if (this.mView != null) {
            printWriter.println("  width: " + ((QSPanel) this.mView).getWidth());
            printWriter.println("  height: " + ((QSPanel) this.mView).getHeight());
            printWriter.println("  translationY: " + ((QSPanel) this.mView).getTranslationY());
        }
    }

    public QSPanel.QSTileLayout getTileLayout() {
        return ((QSPanel) this.mView).getTileLayout();
    }

    public final QSTileView getTileView() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            if (Objects.equals(tileRecord.tile.getTileSpec(), "work")) {
                return tileRecord.tileView;
            }
        }
        return null;
    }

    public abstract void onConfigurationChanged();

    @Override // com.android.systemui.util.ViewController
    public void onInit() {
        QSPanel qSPanel = (QSPanel) this.mView;
        QSLogger qSLogger = this.mQSLogger;
        qSPanel.mQsLogger = qSLogger;
        qSPanel.mTileLayout = qSPanel.getOrCreateTileLayout();
        QSPanel qSPanel2 = (QSPanel) this.mView;
        qSLogger.logAllTilesChangeListening(qSPanel2.mListening, qSPanel2.getDumpableTag(), "");
        this.mHost.addCallback(this.mQSHostCallback);
    }

    public void onSplitShadeChanged(boolean z) {
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        QSPanel qSPanel = (QSPanel) this.mView;
        qSPanel.mOnConfigurationChangedListeners.add(this.mOnConfigurationChangedListener);
        if (((QSPanel) this.mView).mHadConfigurationChangeWhileDetached) {
            QSPanel.OnConfigurationChangedListener onConfigurationChangedListener = this.mOnConfigurationChangedListener;
            ((QSPanelControllerBase$$ExternalSyntheticLambda1) onConfigurationChangedListener).f$0.mConfigurationListener.onConfigChanged(getContext().getResources().getConfiguration());
        }
        setTiles();
        this.mLastOrientation = getResources().getConfiguration().orientation;
        this.mLastScreenLayout = getResources().getConfiguration().screenLayout;
        this.mQSLogger.logOnViewAttached(this.mLastOrientation, ((QSPanel) this.mView).getDumpableTag());
        QSPanel qSPanel2 = (QSPanel) this.mView;
        QSPanel.switchToParent((View) qSPanel2.mTileLayout, qSPanel2, qSPanel2.mMovableContentStartIndex, qSPanel2.getDumpableTag());
        qSPanel2.mTileLayout.setMinRows(1);
        qSPanel2.mTileLayout.setMaxColumns(100);
        ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().addListener(this.mPersonalityChangeListener);
        this.mDumpManager.registerDumpable(((QSPanel) this.mView).getDumpableTag(), this);
        setListening(this.mLastListening);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        this.mQSLogger.logOnViewDetached(this.mLastOrientation, ((QSPanel) this.mView).getDumpableTag());
        QSPanel qSPanel = (QSPanel) this.mView;
        qSPanel.mOnConfigurationChangedListeners.remove(this.mOnConfigurationChangedListener);
        ((QSPanel) this.mView).getTileLayout().setListening(false, this.mUiEventLogger);
        ((QSPanel) this.mView).setListening(false);
        ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().removeListener(this.mPersonalityChangeListener);
        this.mDumpManager.unregisterDumpable(((QSPanel) this.mView).getDumpableTag());
    }

    public void setCollapseExpandAction(Runnable runnable) {
        ((QSPanel) this.mView).setCollapseExpandAction(runnable);
    }

    public void setExpanded(boolean z) {
        QSPanel qSPanel = (QSPanel) this.mView;
        if (qSPanel.mExpanded == z) {
            return;
        }
        this.mQSLogger.logPanelExpanded(z, qSPanel.getDumpableTag());
        ((QSPanel) this.mView).setExpanded(z);
        this.mMetricsLogger.visibility(AFConstants.ACTION_DEVICE_ERROR, z);
        UiEventLogger uiEventLogger = this.mUiEventLogger;
        View view = this.mView;
        if (z) {
            uiEventLogger.log(((QSPanel) view).openPanelEvent());
            for (int i = 0; i < this.mRecords.size(); i++) {
                QSTile qSTile = ((TileRecord) this.mRecords.get(i)).tile;
                this.mMetricsLogger.write(qSTile.populate(new LogMaker(qSTile.getMetricsCategory()).setType(1)));
            }
            return;
        }
        uiEventLogger.log(((QSPanel) view).closePanelEvent());
        OplusQSCustomizerController oplusQSCustomizerController = (OplusQSCustomizerController) this.mQsCustomizerController;
        if (((OplusQSCustomizer) oplusQSCustomizerController.mView).mIsShown) {
            oplusQSCustomizerController.hide(false);
        }
    }

    public void setIsOnKeyguard(boolean z) {
    }

    public void setListening(boolean z) {
        this.mLastListening = z;
        QSPanel qSPanel = (QSPanel) this.mView;
        if (qSPanel.mListening == z) {
            return;
        }
        qSPanel.setListening(z);
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("setListening ", LogUtil.TAG_QS, ((QSPanel) this.mView).getDumpableTag(), z);
        }
        if (((QSPanel) this.mView).getTileLayout() != null) {
            this.mQSLogger.logAllTilesChangeListening(z, ((QSPanel) this.mView).getDumpableTag(), this.mCachedSpecs);
            ((QSPanel) this.mView).getTileLayout().setListening(z, this.mUiEventLogger);
        }
        if (z) {
            ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getQsTileHostHelperEx().checkDefaultCustomTileAvailable();
        }
    }

    public void setSquishinessFraction(float f) {
        ((QSPanel) this.mView).setSquishinessFraction(f);
    }

    public final void setTiles(Collection collection, boolean z) {
        if (this.mDestroyed) {
            return;
        }
        int i = 0;
        boolean z2 = true;
        if (collection.size() <= this.mRecords.size()) {
            Iterator it = collection.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                } else if (((QSTile) it.next()) != ((TileRecord) this.mRecords.get(i2)).tile) {
                    break;
                } else {
                    i2++;
                }
            }
            if (!z2 && i2 < this.mRecords.size()) {
                ArrayList arrayList = this.mRecords;
                List<TileRecord> listSubList = arrayList.subList(i2, arrayList.size());
                for (TileRecord tileRecord : listSubList) {
                    QSPanel.QSTileLayout qSTileLayout = ((QSPanel) this.mView).mTileLayout;
                    if (qSTileLayout != null) {
                        qSTileLayout.removeTile(tileRecord);
                    }
                    tileRecord.tile.removeCallback(tileRecord.callback);
                }
                listSubList.clear();
                this.mCachedSpecs = getTilesSpecs();
            }
        }
        ArrayList arrayList2 = this.mRecords;
        if (z2) {
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TileRecord tileRecord2 = (TileRecord) obj;
                QSPanel.QSTileLayout qSTileLayout2 = ((QSPanel) this.mView).mTileLayout;
                if (qSTileLayout2 != null) {
                    qSTileLayout2.removeTile(tileRecord2);
                }
                tileRecord2.tile.removeCallback(tileRecord2.callback);
            }
            this.mRecords.clear();
            this.mCachedSpecs = "";
            QSFragmentHelper.getInstance().getQsTileMediaContainer().removeTiles();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                QSTile qSTile = (QSTile) it2.next();
                QSTileView qSTileViewCreateTileView = this.mQsTileEx.createTileView(getContext(), qSTile, z);
                TileRecord tileRecord3 = new TileRecord();
                tileRecord3.tile = qSTile;
                tileRecord3.tileView = qSTileViewCreateTileView;
                QSPanel qSPanel = (QSPanel) this.mView;
                qSPanel.getClass();
                QSPanel.AnonymousClass1 anonymousClass1 = new QSPanel.AnonymousClass1();
                anonymousClass1.this$0 = qSPanel;
                anonymousClass1.val$tileRecord = tileRecord3;
                VarHandle.storeStoreFence();
                qSTile.addCallback(anonymousClass1);
                tileRecord3.callback = anonymousClass1;
                qSTileViewCreateTileView.init(qSTile);
                if (!(qSTileViewCreateTileView instanceof OplusQSHighlightTileViewImpl)) {
                    QSPanel.QSTileLayout qSTileLayout3 = qSPanel.mTileLayout;
                    if (qSTileLayout3 != null) {
                        qSTileLayout3.addTile(tileRecord3);
                    }
                } else if (QSFragmentHelper.getInstance().getQsTileMediaContainer() != null) {
                    QSFragmentHelper.getInstance().getQsTileMediaContainer().addTileView(tileRecord3);
                }
                QSTile.State state = qSTile.getState();
                if (qSTile.isTileReady()) {
                    qSTileViewCreateTileView.onStateChanged(state);
                }
                this.mRecords.add(tileRecord3);
                this.mCachedSpecs = getTilesSpecs();
            }
        } else {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TileRecord tileRecord4 = (TileRecord) obj2;
                tileRecord4.tile.addCallback(tileRecord4.callback);
            }
        }
        if (LogUtil.getNormalDebug()) {
            String dumpableTag = ((QSPanel) this.mView).getDumpableTag();
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("createTileView collapsedView=", " context=", z);
            sbM.append(getContext());
            sbM.append(" tiles=");
            sbM.append(this.mCachedSpecs);
            LogUtil.d(LogUtil.TAG_QS, dumpableTag, sbM.toString());
        }
    }

    public final void updateDrawable(List list) {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSTileView qSTileView = ((TileRecord) obj).tileView;
            if (qSTileView != null) {
                qSTileView.onDrawableUpdate(list, true);
            }
        }
    }

    public final void updateIconTint() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSTileView qSTileView = ((TileRecord) obj).tileView;
            if (qSTileView != null) {
                qSTileView.getIcon().onIconTintUpdate();
            }
        }
    }

    public final void updateOutline(List list) {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSTileView qSTileView = ((TileRecord) obj).tileView;
            if (qSTileView != null) {
                qSTileView.onOutlineUpdate(list);
            }
        }
    }

    public void setTiles() {
        setTiles(this.mHost.getTiles(), false);
    }
}
