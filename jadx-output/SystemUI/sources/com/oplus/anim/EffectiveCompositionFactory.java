package com.oplus.anim;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.oplus.anim.model.EffectiveCompositionCache;
import com.oplus.anim.model.Font;
import com.oplus.anim.parser.EffectiveCompositionParser;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.JsonUtf8Reader;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.Utils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class EffectiveCompositionFactory {
    public static final Map taskCache = new HashMap();
    public static final Set taskIdleListeners = new HashSet();
    public static final byte[] MAGIC = {80, 75, 3, 4};

    public static EffectiveAnimationTask cache(String str, Callable callable) {
        EffectiveAnimationComposition effectiveAnimationComposition = str == null ? null : (EffectiveAnimationComposition) EffectiveCompositionCache.getInstance().cache.get(str);
        if (effectiveAnimationComposition != null) {
            EffectiveCompositionFactory$$ExternalSyntheticLambda0 effectiveCompositionFactory$$ExternalSyntheticLambda0 = new EffectiveCompositionFactory$$ExternalSyntheticLambda0(1);
            effectiveCompositionFactory$$ExternalSyntheticLambda0.f$0 = effectiveAnimationComposition;
            VarHandle.storeStoreFence();
            return new EffectiveAnimationTask(effectiveCompositionFactory$$ExternalSyntheticLambda0, false);
        }
        if (str != null) {
            Map map = taskCache;
            if (map.containsKey(str)) {
                return (EffectiveAnimationTask) map.get(str);
            }
        }
        EffectiveAnimationTask effectiveAnimationTask = new EffectiveAnimationTask(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            EffectiveCompositionFactory$$ExternalSyntheticLambda5 effectiveCompositionFactory$$ExternalSyntheticLambda5 = new EffectiveCompositionFactory$$ExternalSyntheticLambda5(0);
            effectiveCompositionFactory$$ExternalSyntheticLambda5.f$0 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda5.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            effectiveAnimationTask.addListener(effectiveCompositionFactory$$ExternalSyntheticLambda5);
            EffectiveCompositionFactory$$ExternalSyntheticLambda5 effectiveCompositionFactory$$ExternalSyntheticLambda52 = new EffectiveCompositionFactory$$ExternalSyntheticLambda5(1);
            effectiveCompositionFactory$$ExternalSyntheticLambda52.f$0 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda52.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            effectiveAnimationTask.addFailureListener(effectiveCompositionFactory$$ExternalSyntheticLambda52);
            if (!atomicBoolean.get()) {
                Map map2 = taskCache;
                map2.put(str, effectiveAnimationTask);
                if (map2.size() == 1) {
                    notifyTaskCacheIdleListeners();
                }
            }
        }
        return effectiveAnimationTask;
    }

    public static EffectiveAnimationResult fromAssetSync(Context context, String str, String str2) {
        try {
            if (!Utils.safetyEndsWith(str, ".zip") && !Utils.safetyEndsWith(str, ".lottie")) {
                return fromJsonInputStreamSync(context.getAssets().open(str), str2);
            }
            return fromZipStreamSync(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new EffectiveAnimationResult((Throwable) e);
        }
    }

    public static EffectiveAnimationResult fromJsonInputStreamSync(InputStream inputStream, String str) throws IOException {
        try {
            return fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(inputStream))), str, true);
        } finally {
            Utils.closeQuietly(inputStream);
        }
    }

    public static EffectiveAnimationResult fromJsonReaderSyncInternal(JsonUtf8Reader jsonUtf8Reader, String str, boolean z) throws IOException {
        try {
            try {
                EffectiveAnimationComposition effectiveAnimationComposition = EffectiveCompositionParser.parse(jsonUtf8Reader);
                if (str != null) {
                    EffectiveCompositionCache.getInstance().cache.put(str, effectiveAnimationComposition);
                }
                EffectiveAnimationResult effectiveAnimationResult = new EffectiveAnimationResult(effectiveAnimationComposition);
                if (z) {
                    Utils.closeQuietly(jsonUtf8Reader);
                }
                return effectiveAnimationResult;
            } catch (Exception e) {
                EffectiveAnimationResult effectiveAnimationResult2 = new EffectiveAnimationResult((Throwable) e);
                if (z) {
                    Utils.closeQuietly(jsonUtf8Reader);
                }
                return effectiveAnimationResult2;
            }
        } catch (Throwable th) {
            if (z) {
                Utils.closeQuietly(jsonUtf8Reader);
            }
            throw th;
        }
    }

    public static EffectiveAnimationResult fromRawResSync(Context context, int i, String str) throws IOException {
        Boolean bool;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            try {
                try {
                    BufferedSource bufferedSourcePeek = bufferedSourceBuffer.peek();
                    byte[] bArr = MAGIC;
                    int length = bArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            bufferedSourcePeek.close();
                            bool = Boolean.TRUE;
                            break;
                        }
                        if (bufferedSourcePeek.readByte() != bArr[i2]) {
                            bool = Boolean.FALSE;
                            break;
                        }
                        i2++;
                    }
                } catch (Exception unused) {
                    Logger.INSTANCE.getClass();
                    bool = Boolean.FALSE;
                }
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue() ? fromZipStreamSync(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : fromJsonInputStreamSync(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new EffectiveAnimationResult((Throwable) e);
        }
    }

    public static EffectiveAnimationResult fromZipStreamSync(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        try {
            return fromZipStreamSyncInternal(context, zipInputStream, str);
        } finally {
            Utils.closeQuietly(zipInputStream);
        }
    }

    public static EffectiveAnimationResult fromZipStreamSyncInternal(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        EffectiveImageAsset next;
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            EffectiveAnimationComposition effectiveAnimationComposition = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    effectiveAnimationComposition = (EffectiveAnimationComposition) fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(zipInputStream))), null, false).getValue();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th) {
                        Logger.warning("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                    }
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            Logger.warning("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile);
                        fileOutputStream2.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (effectiveAnimationComposition == null) {
                return new EffectiveAnimationResult((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                Iterator<EffectiveImageAsset> it = effectiveAnimationComposition.getImages().values().iterator();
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
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    int width = next.getWidth();
                    int height = next.getHeight();
                    Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
                    if (bitmap.getWidth() != width || bitmap.getHeight() != height) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    next.setBitmap(bitmap);
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (Font font : effectiveAnimationComposition.getFonts().values()) {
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
                Iterator<Map.Entry<String, EffectiveImageAsset>> it2 = effectiveAnimationComposition.getImages().entrySet().iterator();
                while (it2.hasNext()) {
                    EffectiveImageAsset value = it2.next().getValue();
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
                            value.setBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e) {
                            Logger.warning("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, EffectiveImageAsset> entry3 : effectiveAnimationComposition.getImages().entrySet()) {
                if (entry3.getValue().getBitmap() == null) {
                    return new EffectiveAnimationResult((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().getFileName()));
                }
            }
            if (str != null) {
                EffectiveCompositionCache.getInstance().cache.put(str, effectiveAnimationComposition);
            }
            return new EffectiveAnimationResult(effectiveAnimationComposition);
        } catch (IOException e2) {
            return new EffectiveAnimationResult((Throwable) e2);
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
        EffectiveCompositionCache.getInstance().cache.resize(i);
    }
}
