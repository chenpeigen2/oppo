package com.android.systemui.doze.dagger;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.Sensor;
import com.android.systemui.R;
import com.android.systemui.doze.DozeSensors;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.util.HashMap;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RootDozeModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Optional<Sensor>[] providesBrightnessSensors(AsyncSensorManager asyncSensorManager, Context context, DozeParameters dozeParameters) throws Resources.NotFoundException {
            String[] stringArray = dozeParameters.mResources.getStringArray(R.array.doze_brightness_sensor_name_posture_mapping);
            if (stringArray == null) {
                stringArray = new String[0];
            }
            if (stringArray.length == 0) {
                return new Optional[]{Optional.ofNullable(DozeSensors.findSensor(asyncSensorManager, context.getString(R.string.doze_brightness_sensor_type), null))};
            }
            Optional<Sensor>[] optionalArr = new Optional[5];
            for (int i = 0; i < 5; i++) {
                optionalArr[i] = Optional.empty();
            }
            HashMap map = new HashMap();
            int length = stringArray.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str = stringArray[i2];
                if (!map.containsKey(str)) {
                    map.put(str, Optional.ofNullable(DozeSensors.findSensor(asyncSensorManager, context.getString(R.string.doze_brightness_sensor_type), stringArray[i2])));
                }
                Optional<Sensor> optional = (Optional) map.get(str);
                if (optional != null) {
                    optionalArr[i2] = optional;
                }
            }
            return optionalArr;
        }
    }
}
