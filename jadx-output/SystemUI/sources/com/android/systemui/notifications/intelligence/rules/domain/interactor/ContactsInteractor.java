package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ContactsInteractor {
    Object fetchContacts(String str, ContentResolver contentResolver, Continuation continuation);

    Object loadBitmapFromUri(Uri uri, Context context, int i, Continuation continuation);
}
