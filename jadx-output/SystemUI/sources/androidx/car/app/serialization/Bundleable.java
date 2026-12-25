package androidx.car.app.serialization;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.car.app.serialization.Bundler;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Bundleable implements Parcelable {
    public static final Parcelable.Creator<Bundleable> CREATOR = new AnonymousClass1();
    public Bundle mBundle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.car.app.serialization.Bundleable$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(AnonymousClass1.class.getClassLoader());
            Objects.requireNonNull(bundle);
            Bundleable bundleable = new Bundleable();
            bundleable.mBundle = bundle;
            VarHandle.storeStoreFence();
            return bundleable;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Bundleable[i];
        }
    }

    public static Bundleable create(Object obj) {
        Bundleable bundleable = new Bundleable();
        Map map = Bundler.UNOBFUSCATED_TYPE_NAMES;
        String unobfuscatedClassName = Bundler.getUnobfuscatedClassName(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(unobfuscatedClassName));
        }
        bundleable.mBundle = Bundler.toBundle(obj, unobfuscatedClassName, new Bundler.Trace(null, "", new ArrayDeque()));
        return bundleable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Object get() {
        Bundle bundle = this.mBundle;
        Map map = Bundler.UNOBFUSCATED_TYPE_NAMES;
        if (Log.isLoggable("CarApp.Bun", 3)) {
            int i = bundle.getInt("tag_class_type");
            String str = (String) ((ArrayMap) Bundler.BUNDLED_TYPE_NAMES).get(Integer.valueOf(i));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return Bundler.fromBundle(bundle, new Bundler.Trace(null, "", new ArrayDeque()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.mBundle);
    }
}
