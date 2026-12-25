package com.android.systemui.recordissue;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Log;
import android.util.Patterns;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserContextProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShareFilesHandler extends Handler {
    private final List<Uri> screenRecordingUris;
    private final UserContextProvider userContextProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public ShareFilesHandler(List<? extends Uri> list, UserContextProvider userContextProvider, Looper looper) {
        super(looper);
        this.screenRecordingUris = list;
        this.userContextProvider = userContextProvider;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (2 != i) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "received unknown msg.what: "));
            return;
        }
        Uri uri = (Uri) message.getData().getParcelable("com.android.traceur.PERFETTO", Uri.class);
        Uri uri2 = (Uri) message.getData().getParcelable("com.android.traceur.WINSCOPE_ZIP", Uri.class);
        ArrayList arrayList = new ArrayList();
        if (uri != null) {
            arrayList.add(uri);
        }
        if (uri2 != null) {
            arrayList.add(uri2);
        }
        Iterator<T> it = this.screenRecordingUris.iterator();
        while (it.hasNext()) {
            arrayList.add((Uri) it.next());
        }
        Context userContext = this.userContextProvider.getUserContext();
        String str = Build.FINGERPRINT;
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.addFlags(1);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setType("application/vnd.android.systrace");
        Account account = null;
        if (arrayList.isEmpty()) {
            Log.e("Traceur", "There are no URIs to attach to this send intent. An error may have occurred while tracing or retrieving trace files.");
        } else {
            intent.putExtra("android.intent.extra.SUBJECT", ((Uri) arrayList.get(0)).getLastPathSegment());
            intent.putExtra("android.intent.extra.STREAM", new ArrayList(arrayList));
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(new ClipData.Item(Build.FINGERPRINT, null, (Uri) obj));
            }
            intent.setClipData(new ClipData(new ClipDescription(null, new String[]{"application/vnd.android.systrace"}), arrayList2));
        }
        intent.putExtra("android.intent.extra.TEXT", (CharSequence) str);
        AccountManager accountManager = (AccountManager) userContext.getSystemService("account");
        String strConcat = SystemProperties.get("sendbug.preferred.domain");
        if (!strConcat.startsWith("@")) {
            strConcat = "@".concat(strConcat);
        }
        for (Account account2 : accountManager.getAccounts()) {
            if (Patterns.EMAIL_ADDRESS.matcher(account2.name).matches()) {
                if (strConcat.isEmpty() || account2.name.endsWith(strConcat)) {
                    account = account2;
                    break;
                }
                account = account2;
            }
        }
        if (account != null) {
            intent.putExtra("android.intent.extra.EMAIL", new String[]{account.name});
        }
        this.userContextProvider.getUserContext().startActivity(intent.addFlags(272629760));
    }
}
