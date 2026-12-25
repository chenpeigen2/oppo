package com.android.wm.shell.apptoweb;

import android.content.Context;
import android.provider.DeviceConfig;
import android.webkit.URLUtil;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebGenericLinksParser {
    public static final Companion Companion = new Companion(null);
    public static final String FLAG_GENERIC_LINKS = "generic_links_flag";
    private static final String NAMESPACE = "app_compat_overrides";
    private final Context context;
    private final DesktopConfig desktopConfig;
    private final Map<String, String> genericLinksMap = new LinkedHashMap();
    private final ShellExecutor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DeviceConfigListener implements DeviceConfig.OnPropertiesChangedListener {
        public DeviceConfigListener() {
            DeviceConfig.addOnPropertiesChangedListener(AppToWebGenericLinksParser.NAMESPACE, AppToWebGenericLinksParser.this.mainExecutor, this);
        }

        public void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains(AppToWebGenericLinksParser.FLAG_GENERIC_LINKS)) {
                AppToWebGenericLinksParser.this.updateGenericLinksMap();
            }
        }
    }

    public AppToWebGenericLinksParser(Context context, @ShellMainThread ShellExecutor shellExecutor, DesktopConfig desktopConfig) {
        this.context = context;
        this.mainExecutor = shellExecutor;
        this.desktopConfig = desktopConfig;
        if (!desktopConfig.useAppToWebBuildTimeGenericLinks()) {
            new DeviceConfigListener();
        }
        updateGenericLinksMap();
    }

    private final void parseGenericLinkList(String str) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (StringsKt__StringsKt.contains((CharSequence) obj, ':', false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            List listSplit = StringsKt__StringsKt.split((String) obj2, new char[]{':'}, false, (6 & 4) != 0 ? 0 : 2);
            arrayList2.add(TuplesKt.to((String) listSplit.get(0), (String) listSplit.get(1)));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (URLUtil.isNetworkUrl((String) ((Pair) obj3).getSecond())) {
                arrayList3.add(obj3);
            }
        }
        this.genericLinksMap.clear();
        MapsKt__MapsKt.putAll(this.genericLinksMap, arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGenericLinksMap() {
        String string = this.desktopConfig.useAppToWebBuildTimeGenericLinks() ? this.context.getResources().getString(R.string.generic_links_list) : DeviceConfig.getString(NAMESPACE, FLAG_GENERIC_LINKS, "");
        if (string == null) {
            return;
        }
        parseGenericLinkList(string);
    }

    public final String getGenericLink(String str) {
        return this.genericLinksMap.get(str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getFLAG_GENERIC_LINKS$annotations() {
        }

        private Companion() {
        }
    }
}
