package com.android.systemui.people.widget;

import android.app.backup.BackupDataOutput;
import android.app.backup.SharedPreferencesBackupHelper;
import android.app.people.IPeopleManager;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PeopleBackupHelper extends SharedPreferencesBackupHelper {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AppWidgetManager mAppWidgetManager;
    public Context mContext;
    public IPeopleManager mIPeopleManager;
    public PackageManager mPackageManager;
    public UserHandle mUserHandle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SharedFileEntryType {
        public static final /* synthetic */ SharedFileEntryType[] $VALUES;
        public static final SharedFileEntryType CONTACT_URI;
        public static final SharedFileEntryType PEOPLE_TILE_KEY;
        public static final SharedFileEntryType UNKNOWN;
        public static final SharedFileEntryType WIDGET_ID;

        static {
            SharedFileEntryType sharedFileEntryType = new SharedFileEntryType("UNKNOWN", 0);
            UNKNOWN = sharedFileEntryType;
            SharedFileEntryType sharedFileEntryType2 = new SharedFileEntryType("WIDGET_ID", 1);
            WIDGET_ID = sharedFileEntryType2;
            SharedFileEntryType sharedFileEntryType3 = new SharedFileEntryType("PEOPLE_TILE_KEY", 2);
            PEOPLE_TILE_KEY = sharedFileEntryType3;
            SharedFileEntryType sharedFileEntryType4 = new SharedFileEntryType("CONTACT_URI", 3);
            CONTACT_URI = sharedFileEntryType4;
            $VALUES = new SharedFileEntryType[]{sharedFileEntryType, sharedFileEntryType2, sharedFileEntryType3, sharedFileEntryType4};
        }

        public static SharedFileEntryType valueOf(String str) {
            return (SharedFileEntryType) Enum.valueOf(SharedFileEntryType.class, str);
        }

        public static SharedFileEntryType[] values() {
            return (SharedFileEntryType[]) $VALUES.clone();
        }
    }

    @VisibleForTesting
    public PeopleBackupHelper(Context context, UserHandle userHandle, String[] strArr, PackageManager packageManager, IPeopleManager iPeopleManager) {
        super(context, strArr);
        this.mContext = context;
        this.mUserHandle = userHandle;
        this.mPackageManager = packageManager;
        this.mIPeopleManager = iPeopleManager;
        this.mAppWidgetManager = AppWidgetManager.getInstance(context);
    }

    public static SharedFileEntryType getEntryType(Map.Entry entry) throws NumberFormatException {
        String str = (String) entry.getKey();
        SharedFileEntryType sharedFileEntryType = SharedFileEntryType.UNKNOWN;
        if (str == null) {
            return sharedFileEntryType;
        }
        try {
            Integer.parseInt(str);
            try {
                try {
                    return SharedFileEntryType.WIDGET_ID;
                } catch (Exception unused) {
                    Log.w("PeopleBackupHelper", "Malformed value, skipping:" + entry.getValue());
                    return sharedFileEntryType;
                }
            } catch (Exception unused2) {
                Log.w("PeopleBackupHelper", "Malformed value, skipping:" + entry.getValue());
                return sharedFileEntryType;
            }
        } catch (NumberFormatException unused3) {
            if (PeopleTileKey.fromString(str) != null) {
                return SharedFileEntryType.PEOPLE_TILE_KEY;
            }
            try {
                Uri.parse(str);
                return SharedFileEntryType.CONTACT_URI;
            } catch (Exception unused4) {
                return sharedFileEntryType;
            }
        }
    }

    public static List<String> getFilesToBackup() {
        return Collections.singletonList("shared_backup");
    }

    public static boolean isReadyForRestore(IPeopleManager iPeopleManager, PackageManager packageManager, PeopleTileKey peopleTileKey) {
        if (!PeopleTileKey.isValid(peopleTileKey)) {
            return true;
        }
        try {
            packageManager.getPackageInfoAsUser(peopleTileKey.getPackageName(), 0, peopleTileKey.getUserId());
            return iPeopleManager.isConversation(peopleTileKey.getPackageName(), peopleTileKey.getUserId(), peopleTileKey.getShortcutId());
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public static void updateWidgets(Context context) {
        int[] appWidgetIds;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null || (appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) PeopleSpaceWidgetProvider.class))) == null || appWidgetIds.length == 0) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PeopleSpaceWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", appWidgetIds);
        context.sendBroadcast(intent);
    }

    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        if (defaultSharedPreferences.getAll().isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("shared_backup", 0).edit();
        editorEdit.clear();
        int identifier = this.mUserHandle.getIdentifier();
        ArrayList arrayList = new ArrayList();
        AppWidgetManager appWidgetManager = this.mAppWidgetManager;
        if (appWidgetManager != null) {
            for (int i : appWidgetManager.getAppWidgetIds(new ComponentName(this.mContext, (Class<?>) PeopleSpaceWidgetProvider.class))) {
                String strValueOf = String.valueOf(i);
                if (this.mContext.getSharedPreferences(strValueOf, 0).getInt("user_id", -1) == identifier) {
                    arrayList.add(strValueOf);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Set<Map.Entry<String, ?>> setEntrySet = defaultSharedPreferences.getAll().entrySet();
        PeopleBackupHelper$$ExternalSyntheticLambda0 peopleBackupHelper$$ExternalSyntheticLambda0 = new PeopleBackupHelper$$ExternalSyntheticLambda0();
        peopleBackupHelper$$ExternalSyntheticLambda0.f$0 = this;
        peopleBackupHelper$$ExternalSyntheticLambda0.f$1 = editorEdit;
        peopleBackupHelper$$ExternalSyntheticLambda0.f$2 = arrayList;
        VarHandle.storeStoreFence();
        setEntrySet.forEach(peopleBackupHelper$$ExternalSyntheticLambda0);
        editorEdit.apply();
        super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0031 A[SYNTHETIC] */
    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void restoreEntity(android.app.backup.BackupDataInputStream r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.widget.PeopleBackupHelper.restoreEntity(android.app.backup.BackupDataInputStream):void");
    }
}
