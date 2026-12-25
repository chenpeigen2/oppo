package com.oplus.flashback.settings.search;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.android.systemui.R;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.FlavorsHelper;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.settings.AllowedPackagesSettingsActivity;
import com.oplus.flashback.settings.MainSettingsActivity;
import com.oplus.flashback.settings.search.SettingsSearchProxyManager;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.settingslib.provider.OplusSearchIndexablesContract;
import com.oplus.settingslib.provider.OplusSearchIndexablesProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsSearchIndexablesProvider extends OplusSearchIndexablesProvider {
    public static final Companion Companion = new Companion();
    private static final int EMPTY_RES_ID = -1;
    private static final String SPECIAL_VARIABLE_DISABLE = "disable";
    private static final String SPECIAL_VARIABLE_ENABLE = "enable";
    private static final String TAG = "SettingsSearchIndexablesProvider";
    private final ArrayList<Companion.SearchItem> mSearchItems = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SearchItem {
            private Object[] mRef = new Object[16];

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Builder {
                public static final Builder INSTANCE = new Builder();

                public final SearchItem build(Context context, int i, int i2, String str, int i3, int i4, int i5, int[] iArr, String str2, String str3, String str4, String str5, int i6) {
                    SearchItem key = new SearchItem().setRank(i).setIconResID(i2).setKey(str);
                    SettingsSearchIndexablesProvider.Companion.getClass();
                    SearchItem summaryOff = key.setTitle(i3 == -1 ? null : context.getString(i3)).setSummaryOn(i4 == -1 ? null : context.getString(i4)).setSummaryOff(i5 != -1 ? context.getString(i5) : null);
                    iArr.getClass();
                    StringBuilder sb = new StringBuilder();
                    int length = iArr.length;
                    for (int i7 = 0; i7 < length; i7++) {
                        sb.append(context.getString(iArr[i7]));
                        if (i7 != length - 1) {
                            sb.append(";");
                        }
                    }
                    return summaryOff.setScreenTitle(sb.toString()).setClassName(str2).setIntentAction(str3).setIntentTargetPackageName(str4).setIntentTargetClassName(str5).setUserID(i6);
                }
            }

            public final Object[] create() {
                return this.mRef;
            }

            public final String getKey() {
                return (String) this.mRef[12];
            }

            public final Object[] getMRef() {
                return this.mRef;
            }

            public final SearchItem setClassName(String str) {
                this.mRef[7] = str;
                return this;
            }

            public final SearchItem setIconResID(int i) {
                this.mRef[8] = Integer.valueOf(i);
                return this;
            }

            public final SearchItem setIntentAction(String str) {
                this.mRef[9] = str;
                return this;
            }

            public final SearchItem setIntentTargetClassName(String str) {
                this.mRef[11] = str;
                return this;
            }

            public final SearchItem setIntentTargetPackageName(String str) {
                this.mRef[10] = str;
                return this;
            }

            public final SearchItem setKey(String str) {
                this.mRef[12] = str;
                return this;
            }

            public final void setMRef(Object[] objArr) {
                this.mRef = objArr;
            }

            public final SearchItem setRank(int i) {
                this.mRef[0] = Integer.valueOf(i);
                return this;
            }

            public final SearchItem setScreenTitle(String str) {
                this.mRef[6] = str;
                return this;
            }

            public final SearchItem setSummaryOff(String str) {
                this.mRef[3] = str;
                return this;
            }

            public final SearchItem setSummaryOn(String str) {
                this.mRef[2] = str;
                return this;
            }

            public final SearchItem setTitle(String str) {
                this.mRef[1] = str;
                return this;
            }

            public final SearchItem setUserID(int i) {
                this.mRef[13] = Integer.valueOf(i);
                return this;
            }
        }
    }

    private final void autoAddItems(Companion.SearchItem searchItem) {
        this.mSearchItems.add(searchItem);
    }

    private final void clearSearchData() {
        this.mSearchItems.clear();
    }

    private final void initSearchData(Context context) {
        if (FlashBackModule.INSTANCE.getFeatureEnable()) {
            Companion.SearchItem.Builder builder = Companion.SearchItem.Builder.INSTANCE;
            autoAddItems(builder.build(context, 2, R.drawable.settings_smart_convenient, "FlashBack_Settings", R.string.flashback_view_name, -1, -1, new int[]{R.string.assist_feature, R.string.flashback_view_name}, MainSettingsActivity.class.getName(), "oplus.intent.action.FLASHBACK_SETTINGS_ACTIVITY", context.getPackageName(), MainSettingsActivity.class.getName(), -1));
            autoAddItems(builder.build(context, 2, R.drawable.settings_smart_convenient, "FlashBack_App_Settings", R.string.flashback_support_app_title, -1, -1, new int[]{R.string.assist_feature, R.string.flashback_view_name}, AllowedPackagesSettingsActivity.class.getName(), "oplus.intent.action.FLASH_BACK_SUPPORT_APPS_SETTINGS", context.getPackageName(), AllowedPackagesSettingsActivity.class.getName(), -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryNonIndexableKeys$lambda$1(SettingsSearchIndexablesProvider settingsSearchIndexablesProvider, MatrixCursor matrixCursor, AbsSettingsSearchProxy absSettingsSearchProxy) {
        settingsSearchIndexablesProvider.getContext();
        throw null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryNonIndexableKeys(String[] strArr) {
        boolean zIsSupportSeedlingCard;
        LogUtils.d(TAG, "queryNonIndexableKeys!");
        if (!FlashBackModule.INSTANCE.getFeatureEnable()) {
            LogUtils.d(TAG, "queryNonIndexableKeys featureEnable not enabled!");
            return null;
        }
        FlavorsHelper.INSTANCE.getClass();
        if (FlavorsHelper.isExpRegion) {
            if (MonitorManager.getInstance().getMonitorHandler().hasMessages(200)) {
                MonitorManager.getInstance().getMonitorHandler().removeMessages(200);
            }
            MonitorManager.getInstance().getMonitorHandler().sendEmptyMessage(200);
            LogUtils.d(TAG, "queryNonIndexableKeys not support in exp!");
            return null;
        }
        if (MonitorManager.getInstance().isSeedlingSupportReliable) {
            zIsSupportSeedlingCard = MonitorManager.getInstance().supportSeedling;
            ConfigurationManager$$ExternalSyntheticOutline0.m("queryNonIndexableKeys reliable supportSeedling : ", TAG, zIsSupportSeedlingCard);
        } else {
            zIsSupportSeedlingCard = SeedlingTool.isSupportSeedlingCard(getContext());
            MonitorManager.getInstance().setSupportSeedling(zIsSupportSeedlingCard);
            LogUtils.d(TAG, "queryNonIndexableKeys SeedlingTool supportSeedling : " + zIsSupportSeedlingCard);
        }
        if (zIsSupportSeedlingCard && !FlavorsHelper.isExpRegion) {
            LogUtils.d(TAG, "queryNonIndexableKeys internal seedling card not support query!");
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS);
        List<AbsSettingsSearchProxy> proxies = SettingsSearchProxyManager.Companion.getInstance().getProxies();
        SettingsSearchIndexablesProvider$$ExternalSyntheticLambda0 settingsSearchIndexablesProvider$$ExternalSyntheticLambda0 = new SettingsSearchIndexablesProvider$$ExternalSyntheticLambda0();
        settingsSearchIndexablesProvider$$ExternalSyntheticLambda0.f$0 = this;
        settingsSearchIndexablesProvider$$ExternalSyntheticLambda0.f$1 = matrixCursor;
        VarHandle.storeStoreFence();
        proxies.forEach(settingsSearchIndexablesProvider$$ExternalSyntheticLambda0);
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryRawData(String[] strArr) {
        boolean zIsSupportSeedlingCard;
        if (!FlashBackModule.INSTANCE.getFeatureEnable()) {
            LogUtils.d(TAG, "queryRawData feature not enabled!");
            return null;
        }
        FlavorsHelper.INSTANCE.getClass();
        if (FlavorsHelper.isExpRegion) {
            if (MonitorManager.getInstance().getMonitorHandler().hasMessages(200)) {
                MonitorManager.getInstance().getMonitorHandler().removeMessages(200);
            }
            MonitorManager.getInstance().getMonitorHandler().sendEmptyMessage(200);
            LogUtils.d(TAG, "queryRawData not support in exp!");
            return null;
        }
        if (MonitorManager.getInstance().isSeedlingSupportReliable) {
            zIsSupportSeedlingCard = MonitorManager.getInstance().supportSeedling;
            ConfigurationManager$$ExternalSyntheticOutline0.m("queryRawData reliable supportSeedling : ", TAG, zIsSupportSeedlingCard);
        } else {
            zIsSupportSeedlingCard = SeedlingTool.isSupportSeedlingCard(getContext());
            MonitorManager.getInstance().setSupportSeedling(zIsSupportSeedlingCard);
            LogUtils.d(TAG, "queryRawData SeedlingTool supportSeedling : " + zIsSupportSeedlingCard);
        }
        if (zIsSupportSeedlingCard && !FlavorsHelper.isExpRegion) {
            LogUtils.d(TAG, "queryRawData internal seedling card not support query!");
            return null;
        }
        clearSearchData();
        initSearchData(getContext());
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.INDEXABLES_RAW_COLUMNS);
        ArrayList<Companion.SearchItem> arrayList = this.mSearchItems;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Companion.SearchItem searchItem = arrayList.get(i);
            i++;
            matrixCursor.addRow(searchItem.create());
        }
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryXmlResources(String[] strArr) {
        boolean zIsSupportSeedlingCard;
        if (!FlashBackModule.INSTANCE.getFeatureEnable()) {
            LogUtils.d(TAG, "queryXmlResources feature not enabled!");
            return null;
        }
        FlavorsHelper.INSTANCE.getClass();
        if (FlavorsHelper.isExpRegion) {
            if (MonitorManager.getInstance().getMonitorHandler().hasMessages(200)) {
                MonitorManager.getInstance().getMonitorHandler().removeMessages(200);
            }
            MonitorManager.getInstance().getMonitorHandler().sendEmptyMessage(200);
            LogUtils.d(TAG, "queryXmlResources not support in exp!");
            return null;
        }
        if (MonitorManager.getInstance().isSeedlingSupportReliable) {
            zIsSupportSeedlingCard = MonitorManager.getInstance().supportSeedling;
            ConfigurationManager$$ExternalSyntheticOutline0.m("queryXmlResources reliable supportSeedling : ", TAG, zIsSupportSeedlingCard);
        } else {
            zIsSupportSeedlingCard = SeedlingTool.isSupportSeedlingCard(getContext());
            MonitorManager.getInstance().setSupportSeedling(zIsSupportSeedlingCard);
            LogUtils.d(TAG, "queryXmlResources SeedlingTool supportSeedling : " + zIsSupportSeedlingCard);
        }
        if (zIsSupportSeedlingCard && !FlavorsHelper.isExpRegion) {
            LogUtils.d(TAG, "queryXmlResources internal seedling card not support query!");
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.INDEXABLES_XML_RES_COLUMNS);
        SettingsSearchProxyManager.Companion companion = SettingsSearchProxyManager.Companion;
        if (companion.getInstance().getDataSize() <= 0) {
            return matrixCursor;
        }
        companion.getInstance().getProxy(0);
        getContext();
        throw null;
    }
}
