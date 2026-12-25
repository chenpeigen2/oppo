package com.effects.lingguang.sysfx;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class Utils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.effects.lingguang.sysfx.Utils$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels;

        static {
            int[] iArr = new int[jsonUtils.ChromaticAberrationChannels.values().length];
            $SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels = iArr;
            try {
                iArr[jsonUtils.ChromaticAberrationChannels.R_B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels[jsonUtils.ChromaticAberrationChannels.R_G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels[jsonUtils.ChromaticAberrationChannels.G_B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class jsonUtils {
        static String TAG = "Lingguang.SysFX.Utils.json";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public enum ChromaticAberrationChannels {
            R_B,
            R_G,
            G_B
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class ChromaticAberrationConfig {
            public ChromaticAberrationChannels channels = ChromaticAberrationChannels.R_B;
            public float offset = 0.0f;

            public float[] downShiftColor() {
                float[] fArr = {0.0f, 0.0f, 0.0f, 1.0f};
                int i = AnonymousClass1.$SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels[this.channels.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        fArr[1] = 1.0f;
                        return fArr;
                    }
                    if (i != 3) {
                        return fArr;
                    }
                }
                fArr[2] = 1.0f;
                return fArr;
            }

            public float[] upShiftColor() {
                float[] fArr = {0.0f, 0.0f, 0.0f, 1.0f};
                int i = AnonymousClass1.$SwitchMap$com$effects$lingguang$sysfx$Utils$jsonUtils$ChromaticAberrationChannels[this.channels.ordinal()];
                if (i == 1 || i == 2) {
                    fArr[0] = 1.0f;
                    return fArr;
                }
                if (i != 3) {
                    return fArr;
                }
                fArr[1] = 1.0f;
                return fArr;
            }
        }

        public static ChromaticAberrationConfig getChromaticAberration(JSONObject jSONObject, String str, String str2, String str3) throws JSONException {
            ChromaticAberrationConfig chromaticAberrationConfig = new ChromaticAberrationConfig();
            try {
                if (jSONObject.getJSONObject(str).getBoolean("value")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
                    JSONObject jSONObject3 = jSONObject.getJSONObject(str3);
                    chromaticAberrationConfig.offset = (float) jSONObject2.getDouble("value");
                    String string = jSONObject3.getString("selected");
                    int iHashCode = string.hashCode();
                    if (iHashCode != -765898735) {
                        if (iHashCode != 234985914) {
                            if (iHashCode == 838709955 && string.equals("Red & Blue")) {
                                chromaticAberrationConfig.channels = ChromaticAberrationChannels.R_B;
                                return chromaticAberrationConfig;
                            }
                        } else if (string.equals("Red & Green")) {
                            chromaticAberrationConfig.channels = ChromaticAberrationChannels.R_G;
                            return chromaticAberrationConfig;
                        }
                    } else if (string.equals("Green & Blue")) {
                        chromaticAberrationConfig.channels = ChromaticAberrationChannels.G_B;
                        return chromaticAberrationConfig;
                    }
                    Log.w(TAG, "Invalid channel setting for chromatic aberration configuration " + str3);
                }
                return chromaticAberrationConfig;
            } catch (JSONException unused) {
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Failed to parse chromatic aberration configuration ", str, " ", str2, " ");
                sbM.append(str3);
                Log.e("SysFX.Utils.json", sbM.toString());
                return chromaticAberrationConfig;
            }
        }

        public static float[] getColorValue(JSONObject jSONObject, String str) throws JSONException {
            float[] fArr = new float[4];
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str).getJSONObject("value");
                fArr[0] = (float) jSONObject2.getDouble("r");
                fArr[1] = (float) jSONObject2.getDouble("g");
                fArr[2] = (float) jSONObject2.getDouble(HangViewsConstants.JSON_ITEM_BLACK);
                fArr[3] = (float) jSONObject2.getDouble("a");
                return fArr;
            } catch (JSONException unused) {
                MotionLayout$$ExternalSyntheticOutline0.m("Failed to find color value for ", str, TAG);
                return fArr;
            }
        }

        public static float[] getFloat2Value(JSONObject jSONObject, String str) throws JSONException {
            float[] fArr = new float[2];
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str).getJSONObject("value");
                fArr[0] = (float) jSONObject2.getDouble(SurfaceAnimValueHolder.PROPERTY_X);
                fArr[1] = (float) jSONObject2.getDouble(SurfaceAnimValueHolder.PROPERTY_Y);
                return fArr;
            } catch (JSONException unused) {
                MotionLayout$$ExternalSyntheticOutline0.m("Failed to find float2 value for ", str, TAG);
                return fArr;
            }
        }

        public static float getFloatValue(JSONObject jSONObject, String str) {
            try {
                return (float) jSONObject.getJSONObject(str).getDouble("value");
            } catch (JSONException unused) {
                MotionLayout$$ExternalSyntheticOutline0.m("Failed to find float value for ", str, TAG);
                return 0.0f;
            }
        }

        public static int getIntValue(JSONObject jSONObject, String str) {
            try {
                return jSONObject.getJSONObject(str).getInt("value");
            } catch (JSONException unused) {
                MotionLayout$$ExternalSyntheticOutline0.m("Failed to find int value for ", str, TAG);
                return 0;
            }
        }
    }

    public static float[] dp2ToUv(float[] fArr, int i, int i2, DisplayMetrics displayMetrics) {
        return new float[]{dpToUv(fArr[0], i, displayMetrics), dpToUv(fArr[1], i2, displayMetrics)};
    }

    public static float dpToUv(float f, int i, DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, f, displayMetrics) / i;
    }

    public static Bitmap getBitmapFromAssets(Context context, String str) throws IOException {
        AssetManager assets = context.getAssets();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inTargetDensity = displayMetrics.densityDpi;
        InputStream inputStreamOpen = assets.open(str);
        Rect rect = new Rect();
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, rect, options);
        Log.i("GetBitmapFromAssets", "Padding and options: " + rect.toString() + ", " + options.toString());
        inputStreamOpen.close();
        return bitmapDecodeStream;
    }

    public static String inputStreamToString(InputStream inputStream) throws IOException {
        try {
            int iAvailable = inputStream.available();
            byte[] bArr = new byte[iAvailable];
            inputStream.read(bArr, 0, iAvailable);
            return new String(bArr);
        } catch (IOException unused) {
            return null;
        }
    }
}
