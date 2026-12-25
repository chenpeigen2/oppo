package com.android.systemui.screencapture.record.largescreen.data.repository;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ParentUriRepositoryImpl implements ParentUriRepository {
    public static final Companion Companion = new Companion();
    private static final String STORAGE_AUTHORITY = "com.android.externalstorage.documents";
    private static final String TAG = "ParentUriRepository";
    private final CoroutineContext backgroundContext;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepositoryImpl$getParentDirectoryUri$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $mediaStoreUri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$mediaStoreUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParentUriRepositoryImpl.this.new AnonymousClass2(this.$mediaStoreUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Uri uriBuildDocumentUri;
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                Cursor cursorQuery = ParentUriRepositoryImpl.this.context.getContentResolver().query(this.$mediaStoreUri, new String[]{"relative_path"}, null, null, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst() || (string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("relative_path"))) == null) {
                        uriBuildDocumentUri = null;
                    } else {
                        uriBuildDocumentUri = DocumentsContract.buildDocumentUri(ParentUriRepositoryImpl.STORAGE_AUTHORITY, "primary:" + StringsKt__StringsKt.trimEnd(string, '/'));
                    }
                    CloseableKt.closeFinally(cursorQuery, null);
                    return uriBuildDocumentUri;
                } finally {
                }
            } catch (Exception e) {
                Log.e(ParentUriRepositoryImpl.TAG, "Error querying MediaStore for RELATIVE_PATH for " + this.$mediaStoreUri + IssueRecordingState.TAG_TITLE_DELIMITER + e.getMessage(), e);
                return null;
            }
        }
    }

    public ParentUriRepositoryImpl(Context context, CoroutineContext coroutineContext) {
        this.context = context;
        this.backgroundContext = coroutineContext;
    }

    @Override // com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepository
    public Object getParentDirectoryUri(Uri uri, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(uri, null), continuation);
    }
}
