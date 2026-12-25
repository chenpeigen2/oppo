package com.android.systemui.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Size;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ImageLoader {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OversizedImageException extends IOException {
        public OversizedImageException(String str) {
            super(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Res implements Source {
        private final Context context;
        public final int resId;

        public Res(int i, Context context) {
            this.resId = i;
            this.context = context;
        }

        public final Context component2() {
            return this.context;
        }

        public final Res copy(int i, Context context) {
            return new Res(i, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Res)) {
                return false;
            }
            Res res = (Res) obj;
            return this.resId == res.resId && Intrinsics.areEqual(this.context, res.context);
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.resId) * 31;
            Context context = this.context;
            return iHashCode + (context == null ? 0 : context.hashCode());
        }

        public String toString() {
            return "Res(resId=" + this.resId + ", context=" + this.context + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Source {
    }

    Object loadBitmap(Source source, int i, int i2, int i3, Continuation continuation);

    Bitmap loadBitmapSync(ImageDecoder.Source source, int i, int i2, int i3);

    Bitmap loadBitmapSync(Source source, int i, int i2, int i3);

    Object loadDrawable(Icon icon, Context context, int i, int i2, int i3, Continuation continuation);

    Object loadDrawable(Source source, int i, int i2, int i3, Continuation continuation);

    Drawable loadDrawableSync(ImageDecoder.Source source, int i, int i2, int i3);

    Drawable loadDrawableSync(Icon icon, Context context, int i, int i2, int i3);

    @SuppressLint({"UseCompatLoadingForDrawables"})
    Drawable loadDrawableSync(Source source, int i, int i2, int i3);

    Drawable loadIconDrawable(Icon icon, Context context);

    Object loadSize(Icon icon, Context context, Continuation continuation);

    Size loadSizeSync(ImageDecoder.Source source);

    Size loadSizeSync(Icon icon, Context context);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class InputStream implements Source {
        private final Context context;
        private final java.io.InputStream inputStream;

        public InputStream(java.io.InputStream inputStream, Context context) {
            this.inputStream = inputStream;
            this.context = context;
        }

        public final java.io.InputStream component1() {
            return this.inputStream;
        }

        public final Context component2() {
            return this.context;
        }

        public final InputStream copy(java.io.InputStream inputStream, Context context) {
            return new InputStream(inputStream, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InputStream)) {
                return false;
            }
            InputStream inputStream = (InputStream) obj;
            return Intrinsics.areEqual(this.inputStream, inputStream.inputStream) && Intrinsics.areEqual(this.context, inputStream.context);
        }

        public final Context getContext() {
            return this.context;
        }

        public final java.io.InputStream getInputStream() {
            return this.inputStream;
        }

        public final int hashCode() {
            int iHashCode = this.inputStream.hashCode() * 31;
            Context context = this.context;
            return iHashCode + (context == null ? 0 : context.hashCode());
        }

        public String toString() {
            return "InputStream(inputStream=" + this.inputStream + ", context=" + this.context + ")";
        }

        public InputStream(java.io.InputStream inputStream) {
            this(inputStream, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class File implements Source {
        private final java.io.File file;

        public File(String str) {
            this(new java.io.File(str));
        }

        public final java.io.File component1() {
            return this.file;
        }

        public final File copy(java.io.File file) {
            return new File(file);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof File) && Intrinsics.areEqual(this.file, ((File) obj).file);
        }

        public final java.io.File getFile() {
            return this.file;
        }

        public final int hashCode() {
            return this.file.hashCode();
        }

        public String toString() {
            return "File(file=" + this.file + ")";
        }

        public File(java.io.File file) {
            this.file = file;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Uri implements Source {
        private final Context context;
        private final android.net.Uri uri;

        public Uri(String str) {
            this(android.net.Uri.parse(str), null);
        }

        public final android.net.Uri component1() {
            return this.uri;
        }

        public final Context component2() {
            return this.context;
        }

        public final Uri copy(android.net.Uri uri, Context context) {
            return new Uri(uri, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Uri)) {
                return false;
            }
            Uri uri = (Uri) obj;
            return Intrinsics.areEqual(this.uri, uri.uri) && Intrinsics.areEqual(this.context, uri.context);
        }

        public final Context getContext() {
            return this.context;
        }

        public final android.net.Uri getUri() {
            return this.uri;
        }

        public final int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            Context context = this.context;
            return iHashCode + (context == null ? 0 : context.hashCode());
        }

        public String toString() {
            return "Uri(uri=" + this.uri + ", context=" + this.context + ")";
        }

        public Uri(android.net.Uri uri, Context context) {
            this.uri = uri;
            this.context = context;
        }

        public Uri(android.net.Uri uri) {
            this(uri, null);
        }
    }
}
