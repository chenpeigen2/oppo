package com.android.systemui.user.data.repository;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.UserManager;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserIconProvider {
    private final Context appContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final ConcurrentHashMap<UserImageCacheKey, Bitmap> userImageCache = new ConcurrentHashMap<>();
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserImageCacheKey {
        public final int iconSize;
        public final int userId;

        public UserImageCacheKey(int i, int i2) {
            this.userId = i;
            this.iconSize = i2;
        }

        public final UserImageCacheKey copy(int i, int i2) {
            return new UserImageCacheKey(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserImageCacheKey)) {
                return false;
            }
            UserImageCacheKey userImageCacheKey = (UserImageCacheKey) obj;
            return this.userId == userImageCacheKey.userId && this.iconSize == userImageCacheKey.iconSize;
        }

        public final int getIconSize() {
            return this.iconSize;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.iconSize) + (Integer.hashCode(this.userId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("UserImageCacheKey(userId=", this.userId, this.iconSize, ", iconSize=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserIconProvider$clearCacheForUser$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ int $userId;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return ((UserImageCacheKey) ((Map.Entry) obj).getKey()).getUserId() == this.$userId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserIconProvider$getUserImage$1, reason: invalid class name and case insensitive filesystem */
    final class C16981 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserIconProvider.this.getUserImage(0, 0, this);
        }
    }

    public UserIconProvider(Context context, UserManager userManager, CoroutineDispatcher coroutineDispatcher) {
        this.appContext = context;
        this.userManager = userManager;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public final void clearCacheForUser(int i) {
        Set<Map.Entry<UserImageCacheKey, Bitmap>> setEntrySet = this.userImageCache.entrySet();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$userId = i;
        VarHandle.storeStoreFence();
        setEntrySet.removeIf(anonymousClass1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUserImage(int r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.android.systemui.user.data.repository.UserIconProvider.C16981
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.user.data.repository.UserIconProvider$getUserImage$1 r0 = (com.android.systemui.user.data.repository.UserIconProvider.C16981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.data.repository.UserIconProvider$getUserImage$1 r0 = new com.android.systemui.user.data.repository.UserIconProvider$getUserImage$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r8 = r0.L$0
            com.android.systemui.user.data.repository.UserIconProvider$UserImageCacheKey r8 = (com.android.systemui.user.data.repository.UserIconProvider.UserImageCacheKey) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6b
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.user.data.repository.UserIconProvider$UserImageCacheKey r10 = new com.android.systemui.user.data.repository.UserIconProvider$UserImageCacheKey
            r10.<init>(r8, r9)
            java.util.concurrent.ConcurrentHashMap<com.android.systemui.user.data.repository.UserIconProvider$UserImageCacheKey, android.graphics.Bitmap> r2 = r7.userImageCache
            java.lang.Object r2 = r2.get(r10)
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L52
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            android.content.Context r7 = r7.appContext
            android.content.res.Resources r7 = r7.getResources()
            r8.<init>(r7, r2)
            return r8
        L52:
            kotlinx.coroutines.CoroutineDispatcher r2 = r7.backgroundDispatcher
            com.android.systemui.user.data.repository.UserIconProvider$getUserImage$userIcon$1 r5 = new com.android.systemui.user.data.repository.UserIconProvider$getUserImage$userIcon$1
            r5.<init>(r7, r8, r9, r3)
            r0.L$0 = r10
            r0.I$0 = r8
            r0.I$1 = r9
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
            if (r8 != r1) goto L68
            return r1
        L68:
            r6 = r10
            r10 = r8
            r8 = r6
        L6b:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            java.util.concurrent.ConcurrentHashMap<com.android.systemui.user.data.repository.UserIconProvider$UserImageCacheKey, android.graphics.Bitmap> r9 = r7.userImageCache
            r9.put(r8, r10)
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            android.content.Context r7 = r7.appContext
            android.content.res.Resources r7 = r7.getResources()
            r8.<init>(r7, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserIconProvider.getUserImage(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
