package androidx.slice.compat;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.collection.ArraySet;
import androidx.slice.SliceProvider;
import java.util.Collections;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceProviderCompat {
    public final Context mContext;
    public final SliceProvider mProvider;

    public SliceProviderCompat(SliceProvider sliceProvider, Context context) {
        new Handler(Looper.getMainLooper());
        this.mProvider = sliceProvider;
        this.mContext = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("slice_data_all_slice_files", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("slice_data_all_slice_files", Collections.EMPTY_SET);
        if (stringSet.contains("slice_data_androidx.slice.compat.SliceProviderCompat")) {
            return;
        }
        ArraySet arraySet = new ArraySet(stringSet);
        arraySet.add("slice_data_androidx.slice.compat.SliceProviderCompat");
        sharedPreferences.edit().putStringSet("slice_data_all_slice_files", arraySet).commit();
    }

    private Context getContext() {
        return this.mContext;
    }

    public String getCallingPackage() {
        return this.mProvider.getCallingPackage();
    }
}
