package com.oplus.systemui.common.settings.search;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.keyguard.settings.AffordanceActivity;
import com.oplus.settingslib.provider.OplusSearchIndexablesContract;
import com.oplus.settingslib.provider.OplusSearchIndexablesProvider;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy.QuickLaunchSettingsFeatureProxy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import com.oplus.systemui.common.settings.search.SettingsSearchProxyManager;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsSearchIndexablesProvider extends OplusSearchIndexablesProvider {
    public static final Companion Companion = new Companion();
    private static final int EMPTY_RES_ID = -1;
    private static final String SPECIAL_VARIABLE_DISABLE = "disable";
    private static final String SPECIAL_VARIABLE_ENABLE = "enable";
    private static final String TAG = "SettingsSearchIndexablesProvider";
    private final List<SearchItem> mSearchItems = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final String access$getArrayScreenTitle(Companion companion, Context context, int[] iArr) {
            companion.getClass();
            StringBuilder sb = new StringBuilder();
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                sb.append(context.getString(iArr[i]));
                if (i != length - 1) {
                    sb.append(";");
                }
            }
            return sb.toString();
        }

        public static final String access$getString(Companion companion, Context context, int i) {
            companion.getClass();
            if (i == -1) {
                return null;
            }
            return context.getString(i);
        }
    }

    private final void autoAddItems(SearchItem searchItem) {
        this.mSearchItems.add(searchItem);
    }

    private final void clearSearchData() {
        this.mSearchItems.clear();
    }

    private final void initSearchData(Context context) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportFingerprintQuickLaunch()) {
            autoAddItems(SearchItem.Builder.INSTANCE.build(context, 2, R.drawable.settings_fp_quick_launch_ic, "fingerprint_quick_launch", R.string.fingerprint_ql_title, -1, -1, new int[]{R.string.config_QL_settings_search_title, R.string.fingerprint_ql_title}, FpQLSettingsActivity.class.getName(), QuickLaunchSettingsFeatureProxy.ACTION, "com.android.systemui", FpQLSettingsActivity.class.getName(), -1));
        }
        if (AppInfoUtil.isSystemApp(context)) {
            autoAddItems(SearchItem.Builder.INSTANCE.build(context, 2, -1, "assistant", R.string.affordance_settings_assistant, -1, -1, new int[]{R.string.settings_search_sub_title, R.string.affordance_settings_title}, AffordanceActivity.class.getName(), "com.oplus.systemui.action.LOCKSCREEN_SHORTCUTS_SETTING", "com.android.systemui", AffordanceActivity.class.getName(), -1, context.getString(R.string.keywords_affordance_settings_assistant)));
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryNonIndexableKeys(String[] strArr) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "SettingsSearchIndexablesProvider-->queryNonIndexableKeys!");
        }
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS);
        if (getContext() != null) {
            List<AbsSettingsSearchProxy> proxies = SettingsSearchProxyManager.Companion.getInstance().getProxies();
            SettingsSearchIndexablesProvider$queryNonIndexableKeys$2$1 settingsSearchIndexablesProvider$queryNonIndexableKeys$2$1 = new SettingsSearchIndexablesProvider$queryNonIndexableKeys$2$1();
            settingsSearchIndexablesProvider$queryNonIndexableKeys$2$1.$cursor = matrixCursor;
            VarHandle.storeStoreFence();
            proxies.forEach(settingsSearchIndexablesProvider$queryNonIndexableKeys$2$1);
        }
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryRawData(String[] strArr) {
        clearSearchData();
        Context context = getContext();
        if (context != null) {
            initSearchData(context);
        }
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.INDEXABLES_RAW_COLUMNS);
        Iterator<SearchItem> it = this.mSearchItems.iterator();
        while (it.hasNext()) {
            matrixCursor.addRow(it.next().create());
        }
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryXmlResources(String[] strArr) {
        if (getContext() == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(OplusSearchIndexablesContract.INDEXABLES_XML_RES_COLUMNS);
        SettingsSearchProxyManager.Companion companion = SettingsSearchProxyManager.Companion;
        if (companion.getInstance().getDataSize() <= 0) {
            return matrixCursor;
        }
        companion.getInstance().getProxy(0);
        throw null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SearchItem {
        private Object[] mRef = new Object[16];

        public final Object[] create() {
            return this.mRef;
        }

        public final String getKey() {
            Object obj = this.mRef[12];
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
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

        public final SearchItem setKeywords(String str) {
            this.mRef[5] = str;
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public static final Builder INSTANCE = new Builder();

            public final SearchItem build(Context context, int i, int i2, String str, String str2, int i3, int i4, String[] strArr, String str3, String str4, String str5, String str6, int i5) {
                SearchItem title = new SearchItem().setRank(i).setIconResID(i2).setKey(str).setTitle(str2);
                Companion companion = SettingsSearchIndexablesProvider.Companion;
                SearchItem summaryOff = title.setSummaryOn(Companion.access$getString(companion, context, i3)).setSummaryOff(Companion.access$getString(companion, context, i4));
                companion.getClass();
                StringBuilder sb = new StringBuilder();
                int length = strArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    sb.append(strArr[i6]);
                    if (i6 != length - 1) {
                        sb.append(";");
                    }
                }
                return summaryOff.setScreenTitle(sb.toString()).setClassName(str3).setIntentAction(str4).setIntentTargetPackageName(str5).setIntentTargetClassName(str6).setUserID(i5);
            }

            public final SearchItem build(Context context, int i, int i2, String str, int i3, int i4, int i5, int[] iArr, String str2, String str3, String str4, String str5, int i6) {
                SearchItem key = new SearchItem().setRank(i).setIconResID(i2).setKey(str);
                Companion companion = SettingsSearchIndexablesProvider.Companion;
                return key.setTitle(Companion.access$getString(companion, context, i3)).setSummaryOn(Companion.access$getString(companion, context, i4)).setSummaryOff(Companion.access$getString(companion, context, i5)).setScreenTitle(Companion.access$getArrayScreenTitle(companion, context, iArr)).setClassName(str2).setIntentAction(str3).setIntentTargetPackageName(str4).setIntentTargetClassName(str5).setUserID(i6);
            }

            public final SearchItem build(Context context, int i, int i2, String str, int i3, int i4, int i5, int[] iArr, String str2, String str3, String str4, String str5, int i6, String str6) {
                SearchItem key = new SearchItem().setRank(i).setIconResID(i2).setKey(str);
                Companion companion = SettingsSearchIndexablesProvider.Companion;
                return key.setTitle(Companion.access$getString(companion, context, i3)).setSummaryOn(Companion.access$getString(companion, context, i4)).setSummaryOff(Companion.access$getString(companion, context, i5)).setScreenTitle(Companion.access$getArrayScreenTitle(companion, context, iArr)).setClassName(str2).setIntentAction(str3).setIntentTargetPackageName(str4).setIntentTargetClassName(str5).setUserID(i6).setKeywords(str6);
            }
        }
    }
}
