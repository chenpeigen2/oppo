package com.oplus.systemui.plugins.qs.customize.viewmodel;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.DataConvertorKt;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileDataViewModelMapper;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.base.util.SeparateTileInfoData;
import com.oplus.systemui.qs.tiles.AliPayTile;
import com.oplus.systemui.qs.tiles.AliScanTile;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplus.systemui.qs.tiles.OplusInnerFakeTile;
import com.oplus.systemui.qs.tiles.ScreenshotTile;
import com.oplus.systemui.qs.tiles.SuperPowerSaveModeTile;
import com.oplus.systemui.qs.tiles.WeChatScanTile;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import com.oplusos.systemui.common.viewholder.GridViewHolderKt;
import com.oplusos.systemui.qs.tiles.WeChatPayTile;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatisticHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatisticHandler";
    private final ContextInstance contextInstance;
    private TileEditViewModel editViewModel;
    private final List<String> entryTile = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{AliPayTile.TILE_SPEC, AliScanTile.TILE_SPEC, CalculatorTile.TILE_SPEC, "clear", "lockscreen", ScreenshotTile.TILE_SPEC, SuperPowerSaveModeTile.TILE_SPEC, WeChatScanTile.TILE_SPEC, WeChatPayTile.TILE_SPEC, "QRCodeScanner"});
    private final List<String> noneTile = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"innerFake_device", OplusInnerFakeTile.SPEC_MEDIA});
    private String beforeTilesMessage = "";
    private final StatisticHandler$receiver$1 receiver = new BroadcastReceiver() { // from class: com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler$receiver$1
        public final String getTileString(List list, int i, Integer num) {
            String str;
            if (i == 0) {
                return "";
            }
            List list2 = list;
            StatisticHandler statisticHandler = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            int i2 = 0;
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                GridData gridData = (GridData) obj;
                if (gridData.getData() != null) {
                    int iIntValue = num != null ? num.intValue() : i3 / i;
                    int i5 = i3 % i;
                    int i6 = i5 / 4;
                    int i7 = i5 % 4;
                    TileDataViewModelMapper.Companion companion = TileDataViewModelMapper.Companion;
                    String specFromGridData = companion.getSpecFromGridData(gridData);
                    int statisticState = statisticHandler.getStatisticState(companion.getStateFromGridData(gridData), specFromGridData);
                    if (StringsKt__StringsKt.contains((CharSequence) specFromGridData, (CharSequence) "custom(", false)) {
                        specFromGridData = statisticHandler.getStaticSpec(specFromGridData);
                    }
                    str = specFromGridData + "-(1,1)-(" + iIntValue + "," + i7 + "," + i6 + ")-" + statisticState;
                } else {
                    str = "";
                }
                arrayList.add(str);
                i3 = i4;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((String) obj2).length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ";", null, null, null, 62);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String string;
            TileEditState.Normal normal;
            String string2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onReceive:", intent != null ? intent.getAction() : null, "StatisticHandler-->", "SystemUi--QuickSettings");
            }
            TileEditViewModel tileEditViewModel = this.this$0.editViewModel;
            if (tileEditViewModel != null) {
                StatisticHandler statisticHandler = this.this$0;
                TileEditState.Normal normalState = tileEditViewModel.getNormalState();
                int size = normalState.getOtherAddedTiles().size() + normalState.getAllPersonalTiles().size();
                SeparateTileInfoData separateTileInfoData = SeparateQSStatisicUtil.getSeparateTileInfoData();
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(size, "tilesSize:", "  A:");
                sbM.append(normalState.getAllPersonalTiles().size());
                sbM.append("  B:");
                sbM.append(normalState.getOtherAddedTiles().size());
                separateTileInfoData.setQsTilesCount(sbM.toString());
                Context sysUiContext = context == null ? statisticHandler.getContextInstance().getSysUiContext() : context;
                List<GridData> allPersonalTiles = normalState.getAllPersonalTiles();
                List<Loc> allPersonalTilesLoc = normalState.getAllPersonalTilesLoc();
                Iterator<T> it = allPersonalTiles.iterator();
                Iterator<T> it2 = allPersonalTilesLoc.iterator();
                ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(allPersonalTiles, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(allPersonalTilesLoc, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    Object next = it.next();
                    Loc loc = (Loc) it2.next();
                    GridData gridData = (GridData) next;
                    if (gridData.getData() != null) {
                        SpanSize spanSizeRevertToTwoCols = DataConvertorKt.revertToTwoCols(gridData.getSize());
                        TileDataViewModelMapper.Companion companion = TileDataViewModelMapper.Companion;
                        String specFromGridData = companion.getSpecFromGridData(gridData);
                        int iAccess$resolvePersonalTileStatisticState = StatisticHandler.access$resolvePersonalTileStatisticState(statisticHandler, sysUiContext, specFromGridData, companion.getStateFromGridData(gridData));
                        if (StringsKt__StringsKt.contains((CharSequence) specFromGridData, (CharSequence) "custom(", false)) {
                            specFromGridData = statisticHandler.getStaticSpec(specFromGridData);
                        }
                        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(specFromGridData, "-");
                        normal = normalState;
                        sbM16m.append(MutableVectorKt$$ExternalSyntheticOutline0.m("(", spanSizeRevertToTwoCols.getColSpan(), spanSizeRevertToTwoCols.getRowSpan(), ",", ")"));
                        sbM16m.append("-");
                        int pageIndex = loc.getPageIndex();
                        int startCol = loc.getStartCol();
                        int startRow = loc.getStartRow();
                        StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("(", pageIndex, startCol, ",", ",");
                        sbM2.append(startRow);
                        sbM2.append(")");
                        sbM16m.append(sbM2.toString());
                        sbM16m.append("-");
                        sbM16m.append(iAccess$resolvePersonalTileStatisticState);
                        string2 = sbM16m.toString();
                    } else {
                        normal = normalState;
                        string2 = "";
                    }
                    arrayList.add(string2);
                    normalState = normal;
                }
                TileEditState.Normal normal2 = normalState;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, null, 62);
                if (context != null) {
                    CellCalculatorManager companion2 = CellCalculatorManager.Companion.getInstance(context);
                    if (context.getResources().getConfiguration().orientation == 1) {
                        string = getTileString(normal2.getOtherAddedTiles(), companion2.getNoPersonalRowCountPort() * 4, null);
                    } else {
                        int noPersonalRowCountLandLeft = companion2.getNoPersonalRowCountLandLeft() * 4;
                        List listTake = CollectionsKt___CollectionsKt.take(normal2.getOtherAddedTiles(), noPersonalRowCountLandLeft);
                        List listDrop = CollectionsKt___CollectionsKt.drop(normal2.getOtherAddedTiles(), noPersonalRowCountLandLeft);
                        int noPersonalRowCountLandRight = companion2.getNoPersonalRowCountLandRight() * 4;
                        StringBuilder sb = new StringBuilder();
                        if (noPersonalRowCountLandLeft > 0) {
                            sb.append(getTileString(listTake, noPersonalRowCountLandLeft, 99));
                            sb.append(";");
                        }
                        sb.append(getTileString(listDrop, noPersonalRowCountLandRight, null));
                        string = sb.toString();
                    }
                    SeparateQSStatisicUtil.getSeparateTileInfoData().setQsTilesSpec(strJoinToString$default + ";" + string);
                }
                if (context != null) {
                    SeparateQSStatisicUtil.uploadQsPersonalizedEditStatisticsEvent(context);
                    SeparateQSStatisicUtil.uploadLeftToRightSwitchEvent(context);
                    SeparateQSStatisicUtil.collectQsTopCapsuleClickTypeEvent(context);
                }
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler$registerReceiver$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ TileEditViewModel $editViewModel;
        public /* synthetic */ StatisticHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.editViewModel = this.$editViewModel;
            this.$context.registerReceiverAsUser(this.this$0.receiver, UserHandle.ALL, new IntentFilter("android.intent.action.DATE_CHANGED"), null, SystemUIThreadUtil.getWorkHandler());
        }
    }

    /* JADX WARN: Type inference failed for: r11v7, types: [com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler$receiver$1] */
    public StatisticHandler(ContextInstance contextInstance) {
        this.contextInstance = contextInstance;
    }

    public static final int access$resolvePersonalTileStatisticState(StatisticHandler statisticHandler, Context context, String str, int i) {
        if (Intrinsics.areEqual(str, OplusInnerFakeTile.SPEC_BRIGHTNESS_VOLUME)) {
            return SeparateQSStatisicUtil.getAutoBrightnessStatisticState(context);
        }
        if (statisticHandler.noneTile.contains(str) && i == 0) {
            return 5;
        }
        return statisticHandler.getStatisticState(i, str);
    }

    public final void addOneTile(String str, SpanSize spanSize, IntentTarget intentTarget) {
        SeparateQSStatisicUtil.getEditTitleData().setType(str);
        SeparateQSStatisicUtil.setContext(this.contextInstance.getSysUiContext());
        if (intentTarget != IntentTarget.PERSONAL_LIST) {
            SeparateQSStatisicUtil.getEditTitleData().setAreaAfter("B");
            SeparateQSStatisicUtil.getEditTitleData().setSizeAfter(MutableVectorKt$$ExternalSyntheticOutline0.m("(", spanSize.getColSpan(), spanSize.getRowSpan(), ",", ")"));
            return;
        }
        SeparateQSStatisicUtil.getEditTitleData().setAreaAfter("A");
        if ("innerFake_device".equals(str)) {
            SeparateQSStatisicUtil.getEditTitleData().setSizeAfter(MutableVectorKt$$ExternalSyntheticOutline0.m("(", spanSize.getColSpan(), spanSize.getRowSpan(), ",", ")"));
        } else {
            SeparateQSStatisicUtil.getEditTitleData().setSizeAfter(MutableVectorKt$$ExternalSyntheticOutline0.m("(", DataConvertorKt.revertToTwoCols(spanSize).getColSpan(), spanSize.getRowSpan(), ",", ")"));
        }
    }

    public final ContextInstance getContextInstance() {
        return this.contextInstance;
    }

    public final String getStaticSpec(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(str, '.');
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default(str, ')');
        String strSubstring = "";
        String strSubstring2 = (iLastIndexOf$default == -1 || iLastIndexOf$default2 == -1) ? "" : str.substring(iLastIndexOf$default + 1, iLastIndexOf$default2);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '(', 0, false, 6);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '/', 0, false, 6);
        if (iIndexOf$default2 != -1 && iIndexOf$default != -1) {
            strSubstring = str.substring(iIndexOf$default + 1, iIndexOf$default2);
        }
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(SeparateQSStatisicUtil.getPackageNameHash(strSubstring), UserA11yQsShortcutsRepository.SETTING_SEPARATOR, strSubstring2);
    }

    public final int getStatisticState(int i, String str) {
        if (this.entryTile.contains(str)) {
            if (i == 0) {
                return 3;
            }
            if (i == 1) {
                return 4;
            }
        }
        return i;
    }

    public final String getTilesMessage(TileEditState.Normal normal, PanelPluginInteractor panelPluginInteractor) {
        Object specFromGridData;
        Object next;
        List<GridData> allPersonalTiles = normal.getAllPersonalTiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allPersonalTiles, 10));
        for (GridData gridDataCopy$default : allPersonalTiles) {
            if (gridDataCopy$default.getData() == null) {
                Iterator it = ((Iterable) panelPluginInteractor.getDataFlow().getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (GridViewHolderKt.toUniqueLong(((QsPanelPlugin) next).getSpec()) == gridDataCopy$default.getUniqueId()) {
                        break;
                    }
                }
                gridDataCopy$default = GridData.copy$default(gridDataCopy$default, null, next, 27);
            }
            arrayList.add(gridDataCopy$default);
        }
        TileEditState.Normal normalCopy$default = TileEditState.Normal.copy$default(normal, arrayList, null, null, false, false, 30);
        List<GridData> allPersonalTiles2 = normalCopy$default.getAllPersonalTiles();
        List<Loc> allPersonalTilesLoc = normalCopy$default.getAllPersonalTilesLoc();
        int size = allPersonalTiles2.size();
        String str = "";
        for (int i = 0; i < size; i++) {
            GridData gridData = allPersonalTiles2.get(i);
            try {
                specFromGridData = TileDataViewModelMapper.Companion.getSpecFromGridData(gridData);
            } catch (IllegalStateException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "StatisticHandler-->".concat("e:" + e));
                }
                specFromGridData = Unit.INSTANCE;
            }
            String str2 = str + specFromGridData;
            Loc loc = allPersonalTilesLoc.get(i);
            StringBuilder sb = new StringBuilder("-");
            sb.append(loc.getPageIndex());
            sb.append("-");
            sb.append(loc.getStartCol());
            sb.append("-");
            sb.append(loc.getStartRow());
            sb.append("-");
            sb.append(gridData.getSize().getRowSpan());
            sb.append("-");
            sb.append(gridData.getSize().getColSpan());
            if (i != CollectionsKt__CollectionsKt.getLastIndex(allPersonalTiles2)) {
                sb.append(";");
            }
            str = str2 + ((Object) sb);
        }
        return str;
    }

    public final void registerReceiver(Context context, TileEditViewModel tileEditViewModel) {
        Handler workHandler = SystemUIThreadUtil.getWorkHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$editViewModel = tileEditViewModel;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass1);
    }

    public final void removeOneTile(String str, SpanSize spanSize, IntentTarget intentTarget) {
        SeparateQSStatisicUtil.getEditTitleData().setType(str);
        if (intentTarget == IntentTarget.PERSONAL_LIST) {
            SeparateQSStatisicUtil.getEditTitleData().setAreaBefore("A");
            SeparateQSStatisicUtil.getEditTitleData().setSizeBefore(MutableVectorKt$$ExternalSyntheticOutline0.m("(", DataConvertorKt.revertToTwoCols(spanSize).getColSpan(), spanSize.getRowSpan(), ",", ")"));
        } else {
            SeparateQSStatisicUtil.getEditTitleData().setAreaBefore("B");
            SeparateQSStatisicUtil.getEditTitleData().setSizeBefore(MutableVectorKt$$ExternalSyntheticOutline0.m("(", spanSize.getColSpan(), spanSize.getRowSpan(), ",", ")"));
        }
        SeparateQSStatisicUtil.collectEditTitleTypeEvent(this.contextInstance.getSysUiContext(), "del_type", false);
    }

    public final void setBeforeTilesMessage(String str) {
        this.beforeTilesMessage = str;
    }

    public final void uploadStatistic(TileEditState.Normal normal, PanelPluginInteractor panelPluginInteractor) {
        String tilesMessage = getTilesMessage(normal, panelPluginInteractor);
        if (Intrinsics.areEqual(this.beforeTilesMessage, tilesMessage)) {
            return;
        }
        SeparateQSStatisicUtil.collectQsTileEditChangeEvent(this.contextInstance.getSysUiContext(), this.beforeTilesMessage, tilesMessage);
    }
}
