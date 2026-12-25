package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.content.ContentResolver;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ContactsRepository {
    Object fetchContacts(String str, ContentResolver contentResolver, Continuation continuation);

    Object lookupContact(Uri uri, ContentResolver contentResolver, Continuation continuation);
}
