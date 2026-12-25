package androidx.car.app.versioning;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CarAppApiLevels {
    public static volatile int sLatestCached;
    public static final Object sLock = new Object();

    public static int getLatest() {
        synchronized (sLock) {
            try {
                if (sLatestCached == 0) {
                    sLatestCached = readLatestFromResource();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sLatestCached;
    }

    public static int getOldest() {
        return 1;
    }

    public static int readLatestFromResource() throws IOException, NumberFormatException {
        ClassLoader classLoader = CarAppApiLevels.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        InputStream resourceAsStream = classLoader.getResourceAsStream("car-app-api.level");
        if (resourceAsStream == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Car API level file car-app-api.level not found");
            return 0;
        }
        try {
            String line = new BufferedReader(new InputStreamReader(resourceAsStream)).readLine();
            int i = Integer.parseInt(line);
            if (i >= 1 && i <= 8) {
                return i;
            }
            throw new IllegalStateException("Unrecognized Car API level: " + line);
        } catch (IOException unused) {
            Path$$ExternalSyntheticBUOutline0.m$1("Unable to read Car API level file");
            return 0;
        }
    }
}
