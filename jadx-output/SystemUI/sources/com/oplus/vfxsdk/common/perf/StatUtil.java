package com.oplus.vfxsdk.common.perf;

import android.content.Context;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StatUtil {
    public static final Companion Companion = new Companion();
    private static Stat stats = new Stat();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final EngineStat getEngineStat(long j) {
            if (getStats().getEngineStats().get(Long.valueOf(j)) != null) {
                EngineStat engineStat = getStats().getEngineStats().get(Long.valueOf(j));
                engineStat.getClass();
                return engineStat;
            }
            EngineStat engineStat2 = new EngineStat();
            getStats().getEngineStats().put(Long.valueOf(j), engineStat2);
            return engineStat2;
        }

        public final FileStat getFileStat(String str) {
            if (getStats().getFileStats().get(str) != null) {
                FileStat fileStat = getStats().getFileStats().get(str);
                fileStat.getClass();
                return fileStat;
            }
            FileStat fileStat2 = new FileStat();
            getStats().getFileStats().put(str, fileStat2);
            return fileStat2;
        }

        public final Stat getStats() {
            return StatUtil.stats;
        }

        public final void save(Context context) {
            File externalCacheDir = context.getExternalCacheDir();
            externalCacheDir.getClass();
            String strM = Bundler$$ExternalSyntheticOutline0.m(externalCacheDir.getPath(), "/stat.json");
            Log.d("COETest", "filePath:".concat(strM));
            saveStatToJsonFile(strM, getStats());
            getStats().clear();
        }

        public final void saveStatToJsonFile(String str, Stat stat) {
            String string = stat.toJson().toString();
            FileWriter fileWriter = new FileWriter(new File(str));
            fileWriter.write(string);
            fileWriter.close();
        }

        public final void setStats(Stat stat) {
            StatUtil.stats = stat;
        }
    }
}
