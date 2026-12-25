package com.android.systemui.people.widget;

import android.content.ContentProvider;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleBackupHelper$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PeopleBackupHelper f$0;
    public /* synthetic */ SharedPreferences.Editor f$1;
    public /* synthetic */ List f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws NumberFormatException {
        PeopleBackupHelper peopleBackupHelper = this.f$0;
        SharedPreferences.Editor editor = this.f$1;
        List list = this.f$2;
        Map.Entry entry = (Map.Entry) obj;
        int i = PeopleBackupHelper.$r8$clinit;
        String str = (String) entry.getKey();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iOrdinal = PeopleBackupHelper.getEntryType(entry).ordinal();
        if (iOrdinal == 1) {
            String strValueOf = String.valueOf(entry.getValue());
            if (list.contains(str)) {
                Uri uriWithoutUserId = Uri.parse(strValueOf);
                if (ContentProvider.uriHasUserId(uriWithoutUserId)) {
                    editor.putInt("add_user_id_to_uri_" + str, ContentProvider.getUserIdFromUri(uriWithoutUserId));
                    uriWithoutUserId = ContentProvider.getUriWithoutUserId(uriWithoutUserId);
                }
                editor.putString(str, uriWithoutUserId.toString());
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            Set set = (Set) entry.getValue();
            PeopleTileKey peopleTileKeyFromString = PeopleTileKey.fromString(str);
            if (peopleTileKeyFromString.getUserId() != peopleBackupHelper.mUserHandle.getIdentifier()) {
                return;
            }
            Stream stream = set.stream();
            PeopleBackupHelper$$ExternalSyntheticLambda1 peopleBackupHelper$$ExternalSyntheticLambda1 = new PeopleBackupHelper$$ExternalSyntheticLambda1();
            peopleBackupHelper$$ExternalSyntheticLambda1.f$0 = list;
            VarHandle.storeStoreFence();
            Set<String> set2 = (Set) stream.filter(peopleBackupHelper$$ExternalSyntheticLambda1).collect(Collectors.toSet());
            if (set2.isEmpty()) {
                return;
            }
            peopleTileKeyFromString.setUserId(-1);
            editor.putStringSet(peopleTileKeyFromString.toString(), set2);
            return;
        }
        if (iOrdinal != 3) {
            MotionLayout$$ExternalSyntheticOutline0.m("Key not identified, skipping: ", str, "PeopleBackupHelper");
            return;
        }
        Set<String> set3 = (Set) entry.getValue();
        Uri uri = Uri.parse(String.valueOf(str));
        if (!ContentProvider.uriHasUserId(uri)) {
            if (peopleBackupHelper.mUserHandle.isSystem()) {
                editor.putStringSet(uri.toString(), set3);
                return;
            }
            return;
        }
        int userIdFromUri = ContentProvider.getUserIdFromUri(uri);
        if (userIdFromUri == peopleBackupHelper.mUserHandle.getIdentifier()) {
            Uri uriWithoutUserId2 = ContentProvider.getUriWithoutUserId(uri);
            editor.putInt("add_user_id_to_uri_" + uriWithoutUserId2.toString(), userIdFromUri);
            editor.putStringSet(uriWithoutUserId2.toString(), set3);
        }
    }
}
