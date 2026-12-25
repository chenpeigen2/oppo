package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ResourcesCompat {
    public static final ThreadLocal sTempTypedValue = new ThreadLocal();
    public static final WeakHashMap sColorStateCaches = new WeakHashMap(0);
    public static final Object sColorStateCacheLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ColorStateListCacheEntry {
        public Configuration mConfiguration;
        public int mThemeHash;
        public ColorStateList mValue;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorStateListCacheKey {
        public Resources mResources;
        public Resources.Theme mTheme;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ColorStateListCacheKey.class == obj.getClass()) {
                ColorStateListCacheKey colorStateListCacheKey = (ColorStateListCacheKey) obj;
                if (this.mResources.equals(colorStateListCacheKey.mResources) && Objects.equals(this.mTheme, colorStateListCacheKey.mTheme)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.mResources, this.mTheme);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class FontCallback {
        public final void callbackFailAsync(int i) {
            Handler handler = new Handler(Looper.getMainLooper());
            ResourcesCompat$FontCallback$$ExternalSyntheticLambda1 resourcesCompat$FontCallback$$ExternalSyntheticLambda1 = new ResourcesCompat$FontCallback$$ExternalSyntheticLambda1();
            resourcesCompat$FontCallback$$ExternalSyntheticLambda1.f$0 = this;
            resourcesCompat$FontCallback$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(resourcesCompat$FontCallback$$ExternalSyntheticLambda1);
        }

        public final void callbackSuccessAsync(Typeface typeface) {
            Handler handler = new Handler(Looper.getMainLooper());
            ResourcesCompat$FontCallback$$ExternalSyntheticLambda0 resourcesCompat$FontCallback$$ExternalSyntheticLambda0 = new ResourcesCompat$FontCallback$$ExternalSyntheticLambda0();
            resourcesCompat$FontCallback$$ExternalSyntheticLambda0.f$0 = this;
            resourcesCompat$FontCallback$$ExternalSyntheticLambda0.f$1 = typeface;
            VarHandle.storeStoreFence();
            handler.post(resourcesCompat$FontCallback$$ExternalSyntheticLambda0);
        }

        public abstract void onFontRetrievalFailed(int i);

        public abstract void onFontRetrieved(Typeface typeface);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r4.mThemeHash == r7.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList getColorStateList(android.content.res.Resources.Theme r7, android.content.res.Resources r8, int r9) throws android.content.res.Resources.NotFoundException {
        /*
            androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey r0 = new androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey
            r0.<init>()
            r0.mResources = r8
            r0.mTheme = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r1 = androidx.core.content.res.ResourcesCompat.sColorStateCacheLock
            monitor-enter(r1)
            java.util.WeakHashMap r2 = androidx.core.content.res.ResourcesCompat.sColorStateCaches     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L3b
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            if (r2 == 0) goto L4f
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L3b
            if (r4 <= 0) goto L4f
            java.lang.Object r4 = r2.get(r9)     // Catch: java.lang.Throwable -> L3b
            androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry r4 = (androidx.core.content.res.ResourcesCompat.ColorStateListCacheEntry) r4     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L4f
            android.content.res.Configuration r5 = r4.mConfiguration     // Catch: java.lang.Throwable -> L3b
            android.content.res.Configuration r6 = r8.getConfiguration()     // Catch: java.lang.Throwable -> L3b
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L4c
            if (r7 != 0) goto L3e
            int r5 = r4.mThemeHash     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L48
            goto L3e
        L3b:
            r7 = move-exception
            goto Lba
        L3e:
            if (r7 == 0) goto L4c
            int r5 = r4.mThemeHash     // Catch: java.lang.Throwable -> L3b
            int r6 = r7.hashCode()     // Catch: java.lang.Throwable -> L3b
            if (r5 != r6) goto L4c
        L48:
            android.content.res.ColorStateList r2 = r4.mValue     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            goto L51
        L4c:
            r2.remove(r9)     // Catch: java.lang.Throwable -> L3b
        L4f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            r2 = r3
        L51:
            if (r2 == 0) goto L54
            return r2
        L54:
            android.util.TypedValue r1 = getTypedValue()
            r2 = 1
            r8.getValue(r9, r1, r2)
            int r1 = r1.type
            r2 = 28
            if (r1 < r2) goto L67
            r2 = 31
            if (r1 > r2) goto L67
            goto L78
        L67:
            android.content.res.XmlResourceParser r1 = r8.getXml(r9)
            android.content.res.ColorStateList r3 = androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(r8, r1, r7)     // Catch: java.lang.Exception -> L70
            goto L78
        L70:
            r1 = move-exception
            java.lang.String r2 = "ResourcesCompat"
            java.lang.String r4 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r2, r4, r1)
        L78:
            if (r3 == 0) goto Lb5
            java.lang.Object r1 = androidx.core.content.res.ResourcesCompat.sColorStateCacheLock
            monitor-enter(r1)
            java.util.WeakHashMap r8 = androidx.core.content.res.ResourcesCompat.sColorStateCaches     // Catch: java.lang.Throwable -> L90
            java.lang.Object r2 = r8.get(r0)     // Catch: java.lang.Throwable -> L90
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch: java.lang.Throwable -> L90
            if (r2 != 0) goto L92
            android.util.SparseArray r2 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L90
            r2.<init>()     // Catch: java.lang.Throwable -> L90
            r8.put(r0, r2)     // Catch: java.lang.Throwable -> L90
            goto L92
        L90:
            r7 = move-exception
            goto Lb3
        L92:
            androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry r8 = new androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry     // Catch: java.lang.Throwable -> L90
            android.content.res.Resources r0 = r0.mResources     // Catch: java.lang.Throwable -> L90
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L90
            r8.<init>()     // Catch: java.lang.Throwable -> L90
            r8.mValue = r3     // Catch: java.lang.Throwable -> L90
            r8.mConfiguration = r0     // Catch: java.lang.Throwable -> L90
            if (r7 != 0) goto La5
            r7 = 0
            goto La9
        La5:
            int r7 = r7.hashCode()     // Catch: java.lang.Throwable -> L90
        La9:
            r8.mThemeHash = r7     // Catch: java.lang.Throwable -> L90
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L90
            r2.append(r9, r8)     // Catch: java.lang.Throwable -> L90
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L90
            return r3
        Lb3:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L90
            throw r7
        Lb5:
            android.content.res.ColorStateList r7 = r8.getColorStateList(r9, r7)
            return r7
        Lba:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ResourcesCompat.getColorStateList(android.content.res.Resources$Theme, android.content.res.Resources, int):android.content.res.ColorStateList");
    }

    public static Typeface getFont(int i, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, false, false);
    }

    private static TypedValue getTypedValue() {
        ThreadLocal threadLocal = sTempTypedValue;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface loadFont(android.content.Context r12, int r13, android.util.TypedValue r14, int r15, androidx.core.content.res.ResourcesCompat.FontCallback r16, boolean r17, boolean r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ResourcesCompat.loadFont(android.content.Context, int, android.util.TypedValue, int, androidx.core.content.res.ResourcesCompat$FontCallback, boolean, boolean):android.graphics.Typeface");
    }
}
