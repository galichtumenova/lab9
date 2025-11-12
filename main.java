using System;
using System.Collections.Generic;

public class AudioSystem
{
    public void TurnOn() { Console.WriteLine("Audio system is turned on."); }
    public void SetVolume(int level) { Console.WriteLine($"Audio volume is set to {level}."); }
    public void TurnOff() { Console.WriteLine("Audio system is turned off."); }
}

public class VideoProjector
{
    public void TurnOn() { Console.WriteLine("Video projector is turned on."); }
    public void SetResolution(string resolution) { Console.WriteLine($"Video resolution is set to {resolution}."); }
    public void TurnOff() { Console.WriteLine("Video projector is turned off."); }
}

public class LightingSystem
{
    public void TurnOn() { Console.WriteLine("Lights are turned on."); }
    public void SetBrightness(int level) { Console.WriteLine($"Lights brightness is set to {level}."); }
    public void TurnOff() { Console.WriteLine("Lights are turned off."); }
}

public class HomeTheaterFacade
{
    private AudioSystem audio;
    private VideoProjector video;
    private LightingSystem light;

    public HomeTheaterFacade(AudioSystem audioSystem, VideoProjector videoProjector, LightingSystem lightingSystem)
    {
        audio = audioSystem;
        video = videoProjector;
        light = lightingSystem;
    }

    public void StartMovie()
    {
        Console.WriteLine("Preparing to start the movie...");
        light.TurnOn();
        light.SetBrightness(5);
        audio.TurnOn();
        audio.SetVolume(8);
        video.TurnOn();
        video.SetResolution("HD");
        Console.WriteLine("Movie started.");
    }

    public void EndMovie()
    {
        Console.WriteLine("Shutting down movie...");
        video.TurnOff();
        audio.TurnOff();
        light.TurnOff();
        Console.WriteLine("Movie ended.");
    }
}

public abstract class FileSystemComponent
{
    protected string _name;
    public FileSystemComponent(string name) { _name = name; }
    public abstract void Display(int depth);
    public virtual void Add(FileSystemComponent component) { throw new NotImplementedException(); }
    public virtual void Remove(FileSystemComponent component) { throw new NotImplementedException(); }
    public virtual FileSystemComponent GetChild(int index) { throw new NotImplementedException(); }
}

public class File : FileSystemComponent
{
    public File(string name) : base(name) { }
    public override void Display(int depth)
    {
        Console.WriteLine(new string('-', depth) + " File: " + _name);
    }
}

public class Directory : FileSystemComponent
{
    private List<FileSystemComponent> _children = new List<FileSystemComponent>();
    public Directory(string name) : base(name) { }
    public override void Add(FileSystemComponent component) { _children.Add(component); }
    public override void Remove(FileSystemComponent component) { _children.Remove(component); }
    public override FileSystemComponent GetChild(int index) { return _children[index]; }
    public override void Display(int depth)
    {
        Console.WriteLine(new string('-', depth) + " Directory: " + _name);
        foreach (var c in _children) c.Display(depth + 2);
    }
}

class Program
{
    static void Main(string[] args)
    {
        Console.WriteLine("=== FACADE ===");
        AudioSystem audio = new AudioSystem();
        VideoProjector video = new VideoProjector();
        LightingSystem light = new LightingSystem();
        HomeTheaterFacade home = new HomeTheaterFacade(audio, video, light);
        home.StartMovie();
        Console.WriteLine();
        home.EndMovie();

        Console.WriteLine("\n=== COMPOSITE ===");
        Directory root = new Directory("Root");
        File file1 = new File("File1.txt");
        File file2 = new File("File2.txt");
        Directory subDir = new Directory("SubDirectory");
        File subFile1 = new File("SubFile1.txt");

        root.Add(file1);
        root.Add(file2);
        subDir.Add(subFile1);
        root.Add(subDir);

        root.Display(1);
    }
}
