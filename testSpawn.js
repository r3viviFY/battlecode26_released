const {spawn,exec,spawnSync, execSync} = require("child_process");
console.time("Timer");
const test = spawn(
    "./gradlew", ["run", "--parallel", "--no-daemon","-PteamA=thread_1" ,"-PteamB=noop" ,"-Pmaps=TrainingMap"],{
        cwd: "./battlecode25/java/",
        stdio: "ignore",
    }
);
test.on("exit", (e)=>{
    console.log("done");
    console.timeEnd("Timer");
});
console.time("Timer2");
exec("cd ./battlecode25/java/ && ./gradlew run --parallel -PteamA=thread_1 -PteamB=noop -Pmaps=TrainingMap",(err, stdout)=>{
    console.timeEnd("Timer2");
});

/*
console.time("Timer3");
spawnSync("./gradlew", ["run", "--parallel", "-PteamA=thread_1" ,"-PteamB=noop" ,"-Pmaps=TrainingMap"],{
        cwd: "./battlecode25/java/",
        stdio: "ignore",
    });
console.timeEnd("Timer3");
console.time("Timer4");
execSync("cd ./battlecode25/java/ && ./gradlew run --parallel -PteamA=thread_1 -PteamB=noop -Pmaps=TrainingMap");
console.timeEnd("Timer4");
*/