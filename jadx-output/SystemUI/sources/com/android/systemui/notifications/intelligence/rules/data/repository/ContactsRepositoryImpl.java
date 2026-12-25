package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContactsRepositoryImpl implements ContactsRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Logger logger;
    public static final Companion Companion = new Companion();
    private static final String ID_FIELD = "_id";
    private static final String LOOKUP_KEY_FIELD = "lookup";
    private static final String NAME_FIELD = "display_name";
    private static final String PHOTO_URI_FIELD = "photo_thumb_uri";
    private static final String[] CONTACT_LOOKUP_PROJECTION = {ID_FIELD, LOOKUP_KEY_FIELD, NAME_FIELD, PHOTO_URI_FIELD};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$fetchContacts$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ String $searchQuery;
        int label;
        final /* synthetic */ ContactsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, ContentResolver contentResolver, ContactsRepositoryImpl contactsRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$searchQuery = str;
            this.$contentResolver = contentResolver;
            this.this$0 = contactsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$searchQuery, this.$contentResolver, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            String[] strArr = {Bundler$$ExternalSyntheticOutline0.m("%", this.$searchQuery, "%")};
            ArrayList arrayList = new ArrayList();
            try {
                Cursor cursorQuery = this.$contentResolver.query(ContactsContract.Contacts.CONTENT_URI, ContactsRepositoryImpl.CONTACT_LOOKUP_PROJECTION, "display_name LIKE ?", strArr, null);
                ContactsRepositoryImpl contactsRepositoryImpl = this.this$0;
                while (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        PersonModel.Contact contactAccess$getContactFromCursor = ContactsRepositoryImpl.access$getContactFromCursor(contactsRepositoryImpl, cursorQuery);
                        if (contactAccess$getContactFromCursor != null) {
                            Boxing.boxBoolean(arrayList.add(contactAccess$getContactFromCursor));
                        }
                    } finally {
                    }
                }
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th) {
                this.this$0.logger.e("Unable to fetch contacts", th);
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$lookupContact$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14782 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ Uri $lookupUri;
        int label;
        final /* synthetic */ ContactsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14782(ContentResolver contentResolver, Uri uri, ContactsRepositoryImpl contactsRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$contentResolver = contentResolver;
            this.$lookupUri = uri;
            this.this$0 = contactsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C14782(this.$contentResolver, this.$lookupUri, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14782) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:7:0x0020, B:9:0x0026, B:12:0x002e), top: B:27:0x0020, outer: #0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r1 = 0
                if (r0 != 0) goto L8d
                kotlin.ResultKt.throwOnFailure(r9)
                android.content.ContentResolver r2 = r8.$contentResolver     // Catch: java.lang.Throwable -> L59
                android.net.Uri r3 = r8.$lookupUri     // Catch: java.lang.Throwable -> L59
                java.lang.String[] r4 = com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl.access$getCONTACT_LOOKUP_PROJECTION$cp()     // Catch: java.lang.Throwable -> L59
                r6 = 0
                r7 = 0
                r5 = 0
                android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L59
                com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl r0 = r8.this$0     // Catch: java.lang.Throwable -> L59
                android.net.Uri r2 = r8.$lookupUri     // Catch: java.lang.Throwable -> L59
                if (r9 == 0) goto L2e
                boolean r3 = r9.moveToNext()     // Catch: java.lang.Throwable -> L2b
                if (r3 == 0) goto L2e
                com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel$Contact r0 = com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl.access$getContactFromCursor(r0, r9)     // Catch: java.lang.Throwable -> L2b
                goto L55
            L2b:
                r0 = move-exception
                r2 = r0
                goto L5c
            L2e:
                com.android.systemui.log.core.Logger r0 = com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl.access$getLogger$p(r0)     // Catch: java.lang.Throwable -> L2b
                com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$lookupContact$2$$ExternalSyntheticLambda0 r3 = new com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$lookupContact$2$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L2b
                r4 = 0
                r3.<init>()     // Catch: java.lang.Throwable -> L2b
                com.android.systemui.log.core.LogLevel r4 = com.android.systemui.log.core.LogLevel.ERROR     // Catch: java.lang.Throwable -> L2b
                com.android.systemui.log.core.MessageBuffer r5 = r0.getBuffer()     // Catch: java.lang.Throwable -> L2b
                java.lang.String r6 = r0.getTag()     // Catch: java.lang.Throwable -> L2b
                com.android.systemui.log.core.LogMessage r3 = r5.obtain(r6, r4, r3, r1)     // Catch: java.lang.Throwable -> L2b
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2b
                r3.setStr1(r2)     // Catch: java.lang.Throwable -> L2b
                com.android.systemui.log.core.MessageBuffer r0 = r0.getBuffer()     // Catch: java.lang.Throwable -> L2b
                r0.commit(r3)     // Catch: java.lang.Throwable -> L2b
                r0 = r1
            L55:
                kotlin.io.CloseableKt.closeFinally(r9, r1)     // Catch: java.lang.Throwable -> L59
                return r0
            L59:
                r0 = move-exception
                r9 = r0
                goto L62
            L5c:
                throw r2     // Catch: java.lang.Throwable -> L5d
            L5d:
                r0 = move-exception
                kotlin.io.CloseableKt.closeFinally(r9, r2)     // Catch: java.lang.Throwable -> L59
                throw r0     // Catch: java.lang.Throwable -> L59
            L62:
                com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl r0 = r8.this$0
                com.android.systemui.log.core.Logger r0 = com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl.access$getLogger$p(r0)
                com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$lookupContact$2$$ExternalSyntheticLambda0 r2 = new com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl$lookupContact$2$$ExternalSyntheticLambda0
                r3 = 1
                r2.<init>()
                android.net.Uri r8 = r8.$lookupUri
                com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.ERROR
                com.android.systemui.log.core.MessageBuffer r4 = r0.getBuffer()
                java.lang.String r5 = r0.getTag()
                com.android.systemui.log.core.LogMessage r9 = r4.obtain(r5, r3, r2, r9)
                java.lang.String r8 = r8.toString()
                r9.setStr1(r8)
                com.android.systemui.log.core.MessageBuffer r8 = r0.getBuffer()
                r8.commit(r9)
                return r1
            L8d:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepositoryImpl.C14782.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ContactsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, LogBuffer logBuffer) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.logger = new Logger(logBuffer, "ContactsRepository");
    }

    public static final PersonModel.Contact access$getContactFromCursor(ContactsRepositoryImpl contactsRepositoryImpl, Cursor cursor) {
        Uri lookupUri;
        contactsRepositoryImpl.getClass();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(cursor.getString(cursor.getColumnIndex(ID_FIELD)));
        String string = cursor.getString(cursor.getColumnIndex(LOOKUP_KEY_FIELD));
        String string2 = cursor.getString(cursor.getColumnIndex(NAME_FIELD));
        String string3 = cursor.getString(cursor.getColumnIndex(PHOTO_URI_FIELD));
        if (longOrNull == null || string == null || string2 == null || (lookupUri = ContactsContract.Contacts.getLookupUri(longOrNull.longValue(), string)) == null) {
            return null;
        }
        return new PersonModel.Contact(lookupUri, string2, string3 != null ? Uri.parse(string3) : null);
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepository
    public Object fetchContacts(String str, ContentResolver contentResolver, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(str, contentResolver, this, null), continuation);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.ContactsRepository
    public Object lookupContact(Uri uri, ContentResolver contentResolver, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C14782(contentResolver, uri, this, null), continuation);
    }
}
