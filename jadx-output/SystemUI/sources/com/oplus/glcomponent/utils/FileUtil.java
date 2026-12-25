package com.oplus.glcomponent.utils;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FileUtil {
    public static final FileUtil INSTANCE = new FileUtil();
    private static final String TAG = "FileUtil";
    private static AssetManager mAssets;
    private static Resources mResources;

    private FileUtil() {
    }

    public static /* synthetic */ Bitmap internalBitmap$default(FileUtil fileUtil, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return fileUtil.internalBitmap(str, z);
    }

    private final InputStream internalFromAssets(String str) {
        AssetManager assetManager = mAssets;
        if (assetManager == null) {
            a$$ExternalSyntheticBUOutline0.m("FileUtil have not init.");
            return null;
        }
        if (assetManager == null) {
            return null;
        }
        try {
            return assetManager.open(str);
        } catch (IOException e) {
            a$$ExternalSyntheticBUOutline0.m(Intrinsics.stringPlus(e, "Error reading internal file: "));
            return null;
        }
    }

    private final InputStream internalFromResources(int i) {
        Resources resources = mResources;
        if (resources == null) {
            a$$ExternalSyntheticBUOutline0.m("FileUtil have not init.");
            return null;
        }
        if (resources == null) {
            return null;
        }
        try {
            return resources.openRawResource(i);
        } catch (IOException e) {
            a$$ExternalSyntheticBUOutline0.m(Intrinsics.stringPlus(e, "Error reading internal file: "));
            return null;
        }
    }

    public final void init(AssetManager assetManager, Resources resources) {
        mAssets = assetManager;
        mResources = resources;
    }

    public final Bitmap internalBitmap(String str, boolean z) {
        Bitmap bitmap = null;
        try {
            InputStream inputStreamInternalFromAssets = internalFromAssets(str);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                options.inPremultiplied = z;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamInternalFromAssets, null, options);
                try {
                    CloseableKt.closeFinally(inputStreamInternalFromAssets, null);
                    return bitmapDecodeStream;
                } catch (IOException e) {
                    e = e;
                    bitmap = bitmapDecodeStream;
                    Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(e, "loadBitmapFromAssets: "));
                    return bitmap;
                }
            } finally {
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public final InputStream readInputStreamFromAssets(String str) {
        try {
            try {
                return internalFromAssets(str);
            } catch (Resources.NotFoundException e) {
                Debugger.INSTANCE.e(TAG, "Asset not found: " + str + ",error:" + e);
                return null;
            } catch (IOException unused) {
                Debugger.INSTANCE.e(TAG, "internal: ");
                return null;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final String readTextFromAssets(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream inputStreamInternalFromAssets = internalFromAssets(str);
            if (inputStreamInternalFromAssets != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamInternalFromAssets, Charsets.UTF_8), 8192);
                try {
                    Iterator<Object> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                } finally {
                }
            }
        } catch (Resources.NotFoundException e) {
            Debugger.INSTANCE.e(TAG, "Asset not found: " + str + ",error:" + e);
        } catch (IOException unused) {
            Debugger.INSTANCE.e(TAG, "internal: ");
        }
        return sb.toString();
    }

    public final String readTextFromResources(int i) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream inputStreamInternalFromResources = internalFromResources(i);
            if (inputStreamInternalFromResources != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamInternalFromResources, Charsets.UTF_8), 8192);
                try {
                    Iterator<Object> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                } finally {
                }
            }
        } catch (Resources.NotFoundException e) {
            Debugger.INSTANCE.e(TAG, "Resource not found: " + i + " ,error:" + e);
        } catch (IOException e2) {
            Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(e2, "internal: "));
        }
        return sb.toString();
    }
}
