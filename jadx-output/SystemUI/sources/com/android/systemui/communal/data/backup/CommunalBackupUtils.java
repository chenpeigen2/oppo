package com.android.systemui.communal.data.backup;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.data.db.CommunalDatabase;
import com.android.systemui.communal.data.db.CommunalItemRank;
import com.android.systemui.communal.data.db.CommunalWidgetItem;
import com.android.systemui.communal.nano.CommunalHubState;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalBackupUtils {
    public static final Companion Companion = new Companion();
    private static final String FILE_NAME = "communal_restore";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CommunalBackupUtils(Context context) {
        this.context = context;
    }

    private final File getFile() {
        return new File(this.context.getFilesDir(), FILE_NAME);
    }

    public final void clear() {
        getFile().delete();
    }

    public final CommunalHubState getCommunalHubState() {
        Map map = (Map) CoroutineTracingKt.runBlockingTraced$default(null, new CommunalBackupUtils$getCommunalHubState$widgetsFromDb$1(CommunalDatabase.Companion.getInstance(this.context, null), null), 3);
        ArrayList arrayList = new ArrayList();
        for (CommunalItemRank communalItemRank : map.keySet()) {
            Object obj = map.get(communalItemRank);
            obj.getClass();
            CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
            CommunalHubState.CommunalWidgetItem communalWidgetItem2 = new CommunalHubState.CommunalWidgetItem();
            communalWidgetItem2.rank = communalItemRank.getRank();
            communalWidgetItem2.widgetId = communalWidgetItem.m5579getWidgetIdtEVnVg();
            communalWidgetItem2.componentName = communalWidgetItem.getComponentName();
            communalWidgetItem2.userSerialNumber = communalWidgetItem.getUserSerialNumber();
            communalWidgetItem2.spanY = communalWidgetItem.getSpanY();
            communalWidgetItem2.spanYNew = communalWidgetItem.getSpanYNew();
            arrayList.add(communalWidgetItem2);
        }
        CommunalHubState communalHubState = new CommunalHubState();
        communalHubState.widgets = (CommunalHubState.CommunalWidgetItem[]) arrayList.toArray(new CommunalHubState.CommunalWidgetItem[0]);
        return communalHubState;
    }

    public final byte[] readBytesFromDisk() throws IOException {
        FileInputStream fileInputStream = new FileInputStream(getFile());
        byte[] allBytes = fileInputStream.readAllBytes();
        fileInputStream.close();
        allBytes.getClass();
        return allBytes;
    }

    public final void writeBytesToDisk(byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(getFile());
        fileOutputStream.write(bArr);
        fileOutputStream.close();
    }
}
