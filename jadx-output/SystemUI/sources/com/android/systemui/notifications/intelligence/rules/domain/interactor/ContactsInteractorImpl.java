package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepository;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContactsInteractorImpl implements ContactsInteractor {
    private final ContactsRepository contactsRepository;
    private final ImageLoader imageLoader;

    public ContactsInteractorImpl(ContactsRepository contactsRepository, ImageLoader imageLoader) {
        this.contactsRepository = contactsRepository;
        this.imageLoader = imageLoader;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.ContactsInteractor
    public Object fetchContacts(String str, ContentResolver contentResolver, Continuation continuation) {
        return this.contactsRepository.fetchContacts(str, contentResolver, continuation);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.ContactsInteractor
    public Object loadBitmapFromUri(Uri uri, Context context, int i, Continuation continuation) {
        ImageLoader.Uri uri2 = new ImageLoader.Uri(uri, context);
        ImageLoader imageLoader = this.imageLoader;
        ImageLoader.Companion companion = ImageLoader.Companion;
        return imageLoader.loadBitmap(uri2, i, i, 0, continuation);
    }
}
