package com.oplus.pantanal.seedling.serviceLayer;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import com.oplus.channel.client.provider.ChannelClientProvider;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseSeedlingCardStrategyProvider extends ChannelClientProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BaseSeedlingCardStrategyProvider";
    private ArrayList<String> allowVisitPackageNameList;
    private PackageManager packageManager;
    private final ArrayList<Integer> sysAppUids = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BaseSeedlingCardStrategyProvider() {
        ArrayList<String> arrayList = new ArrayList<>();
        this.allowVisitPackageNameList = arrayList;
        arrayList.add("com.coloros.assistantscreen");
        this.allowVisitPackageNameList.add("com.oplus.assistantscreen");
        this.allowVisitPackageNameList.add("com.oplus.cardservice");
        this.allowVisitPackageNameList.add("com.oplus.smartengine");
    }

    private final boolean checkCallPermission() {
        Context applicationContext;
        int callingUid = Binder.getCallingUid();
        if (this.sysAppUids.contains(Integer.valueOf(callingUid))) {
            return true;
        }
        if (callingUid == Process.myUid() || callingUid == 1000) {
            this.sysAppUids.add(Integer.valueOf(callingUid));
            return true;
        }
        if (CollectionsKt___CollectionsKt.contains(this.allowVisitPackageNameList, getCallingPackage())) {
            this.sysAppUids.add(Integer.valueOf(callingUid));
            return true;
        }
        PackageManager packageManager = this.packageManager;
        if (packageManager == null) {
            Context context = getContext();
            packageManager = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getPackageManager();
        }
        this.packageManager = packageManager;
        try {
            packageManager.getClass();
            String nameForUid = packageManager.getNameForUid(callingUid);
            if (nameForUid != null) {
                PackageManager packageManager2 = this.packageManager;
                packageManager2.getClass();
                if ((packageManager2.getApplicationInfo(nameForUid, 0).flags & 1) == 1) {
                    this.sysAppUids.add(Integer.valueOf(callingUid));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("checkPermission error:", e.getMessage(), Logger.INSTANCE, TAG);
        }
        Logger.INSTANCE.d(TAG, "checkPermission:result: true");
        return true;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (checkCallPermission()) {
            return super.call(str, str2, bundle);
        }
        Logger.INSTANCE.e(TAG, "call permission limit !");
        return null;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (checkCallPermission()) {
            return super.delete(uri, str, strArr);
        }
        Logger.INSTANCE.e(TAG, "delete permission limit !");
        return 0;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (checkCallPermission()) {
            return super.insert(uri, contentValues);
        }
        Logger.INSTANCE.e(TAG, "insert permission limit !");
        return null;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            this.allowVisitPackageNameList.add(context.getPackageName());
        }
        return super.onCreate();
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (checkCallPermission()) {
            return super.query(uri, strArr, str, strArr2, str2);
        }
        Logger.INSTANCE.e(TAG, "query permission limit !");
        return null;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (checkCallPermission()) {
            return super.update(uri, contentValues, str, strArr);
        }
        Logger.INSTANCE.e(TAG, "update permission limit !");
        return 0;
    }
}
