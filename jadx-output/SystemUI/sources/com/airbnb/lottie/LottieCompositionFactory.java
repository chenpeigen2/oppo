package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Looper;
import android.util.Base64;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.JsonUtf8Reader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class LottieCompositionFactory {
    public static final Map taskCache = new HashMap();
    public static final Set taskIdleListeners = new HashSet();
    public static final byte[] ZIP_MAGIC = {80, 75, 3, 4};
    public static final byte[] GZIP_MAGIC = {31, -117, 8};

    public static LottieTask cache(Looper looper, String str, Callable callable, Runnable runnable) {
        LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.getInstance().get(str);
        LottieTask lottieTask = lottieComposition != null ? new LottieTask(looper, lottieComposition) : null;
        if (str != null) {
            Map map = taskCache;
            if (map.containsKey(str)) {
                LottieTask lottieTask2 = (LottieTask) map.get(str);
                if (lottieTask2.getLooper() == looper) {
                    lottieTask = lottieTask2;
                }
            }
        }
        if (lottieTask != null) {
            if (runnable != null) {
                runnable.run();
            }
            return lottieTask;
        }
        LottieTask lottieTask3 = new LottieTask(looper, callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            LottieCompositionFactory$$ExternalSyntheticLambda5 lottieCompositionFactory$$ExternalSyntheticLambda5 = new LottieCompositionFactory$$ExternalSyntheticLambda5(0);
            lottieCompositionFactory$$ExternalSyntheticLambda5.f$0 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda5.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            lottieTask3.addListener(lottieCompositionFactory$$ExternalSyntheticLambda5);
            LottieCompositionFactory$$ExternalSyntheticLambda5 lottieCompositionFactory$$ExternalSyntheticLambda52 = new LottieCompositionFactory$$ExternalSyntheticLambda5(1);
            lottieCompositionFactory$$ExternalSyntheticLambda52.f$0 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda52.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            lottieTask3.addFailureListener(lottieCompositionFactory$$ExternalSyntheticLambda52);
            if (!atomicBoolean.get()) {
                Map map2 = taskCache;
                map2.put(str, lottieTask3);
                if (map2.size() == 1) {
                    notifyTaskCacheIdleListeners();
                }
            }
        }
        return lottieTask3;
    }

    public static LottieResult fromAssetSync(Context context, String str, String str2) {
        LottieComposition lottieComposition = str2 == null ? null : LottieCompositionCache.getInstance().get(str2);
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getAssets().open(str)));
            return matchesMagicBytes(bufferedSourceBuffer, ZIP_MAGIC).booleanValue() ? fromZipStreamSync(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str2) : matchesMagicBytes(bufferedSourceBuffer, GZIP_MAGIC).booleanValue() ? fromJsonInputStreamSync(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str2) : fromJsonReaderSyncInternal(JsonReader.of(bufferedSourceBuffer), str2, true);
        } catch (IOException e) {
            return new LottieResult(e);
        }
    }

    public static LottieResult fromJsonInputStreamSync(InputStream inputStream, String str) {
        return fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(inputStream))), str, true);
    }

    public static LottieResult fromJsonReaderSyncInternal(JsonUtf8Reader jsonUtf8Reader, String str, boolean z) throws IOException {
        LottieComposition lottieComposition;
        try {
            if (str == null) {
                lottieComposition = null;
            } else {
                try {
                    lottieComposition = LottieCompositionCache.getInstance().get(str);
                } catch (Exception e) {
                    LottieResult lottieResult = new LottieResult(e);
                    if (z) {
                        Utils.closeQuietly(jsonUtf8Reader);
                    }
                    return lottieResult;
                }
            }
            if (lottieComposition != null) {
                LottieResult lottieResult2 = new LottieResult(lottieComposition);
                if (z) {
                    Utils.closeQuietly(jsonUtf8Reader);
                }
                return lottieResult2;
            }
            LottieComposition lottieComposition2 = LottieCompositionMoshiParser.parse(jsonUtf8Reader);
            if (str != null) {
                LottieCompositionCache.getInstance().cache.put(str, lottieComposition2);
            }
            LottieResult lottieResult3 = new LottieResult(lottieComposition2);
            if (z) {
                Utils.closeQuietly(jsonUtf8Reader);
            }
            return lottieResult3;
        } catch (Throwable th) {
            if (z) {
                Utils.closeQuietly(jsonUtf8Reader);
            }
            throw th;
        }
    }

    public static LottieTask fromRawRes(Context context, int i, String str) {
        Looper mainLooper = context.getMainLooper();
        WeakReference weakReference = new WeakReference(context);
        Context applicationContext = context.getApplicationContext();
        LottieCompositionFactory$$ExternalSyntheticLambda8 lottieCompositionFactory$$ExternalSyntheticLambda8 = new LottieCompositionFactory$$ExternalSyntheticLambda8();
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$0 = weakReference;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$1 = applicationContext;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$2 = i;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$3 = str;
        VarHandle.storeStoreFence();
        return cache(mainLooper, str, lottieCompositionFactory$$ExternalSyntheticLambda8, null);
    }

    public static LottieResult fromRawResSync(Context context, int i, String str) {
        LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (matchesMagicBytes(bufferedSourceBuffer, ZIP_MAGIC).booleanValue()) {
                return fromZipStreamSync(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (!matchesMagicBytes(bufferedSourceBuffer, GZIP_MAGIC).booleanValue()) {
                return fromJsonReaderSyncInternal(JsonReader.of(bufferedSourceBuffer), str, true);
            }
            try {
                return fromJsonInputStreamSync(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str);
            } catch (IOException e) {
                return new LottieResult(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new LottieResult(e2);
        }
    }

    public static LottieResult fromZipStreamSync(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        try {
            return fromZipStreamSyncInternal(context, zipInputStream, str);
        } finally {
            Utils.closeQuietly(zipInputStream);
        }
    }

    public static LottieResult fromZipStreamSyncInternal(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        LottieComposition lottieComposition;
        LottieImageAsset next;
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            lottieComposition = null;
        } else {
            try {
                lottieComposition = LottieCompositionCache.getInstance().get(str);
            } catch (IOException e) {
                return new LottieResult(e);
            }
        }
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        LottieComposition lottieComposition2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                lottieComposition2 = (LottieComposition) fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(zipInputStream))), null, false).getValue();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new LottieResult(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    Logger.warning("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        fileOutputStream.close();
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            Logger.warning("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile);
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream2.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } finally {
                }
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (lottieComposition2 == null) {
            return new LottieResult(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator<LottieImageAsset> it = lottieComposition2.getImages().values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getFileName().equals(str4)) {
                    break;
                }
            }
            if (next != null) {
                next.setBitmap(Utils.resizeBitmapIfNeeded((Bitmap) entry.getValue(), next.getWidth(), next.getHeight()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (Font font : lottieComposition2.getFonts().values()) {
                if (font.getFamily().equals(entry2.getKey())) {
                    font.setTypeface((Typeface) entry2.getValue());
                    z = true;
                }
            }
            if (!z) {
                Logger.warning("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, LottieImageAsset>> it2 = lottieComposition2.getImages().entrySet().iterator();
            while (it2.hasNext()) {
                LottieImageAsset value = it2.next().getValue();
                if (value == null) {
                    return null;
                }
                String fileName = value.getFileName();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                        value.setBitmap(Utils.resizeBitmapIfNeeded(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), value.getWidth(), value.getHeight()));
                    } catch (IllegalArgumentException e2) {
                        Logger.warning("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            LottieCompositionCache.getInstance().cache.put(str, lottieComposition2);
        }
        return new LottieResult(lottieComposition2);
    }

    public static Boolean matchesMagicBytes(BufferedSource bufferedSource, byte[] bArr) throws IOException {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b : bArr) {
                if (bufferedSourcePeek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            Logger.INSTANCE.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void notifyTaskCacheIdleListeners() {
        ArrayList arrayList = new ArrayList(taskIdleListeners);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public static String rawResCacheKey(int i, Context context) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static void setMaxCacheSize(int i) {
        LottieCompositionCache.getInstance().cache.resize(i);
    }

    public static LottieTask fromRawRes(int i, Context context) {
        return fromRawRes(context, i, rawResCacheKey(i, context));
    }
}
