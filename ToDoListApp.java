import java.util.*;
class Task
{
	private String title;
	private boolean isComplete;
	
	public Task(String title)
	{
		this.title=title;
		this.isComplete=false;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public boolean isComplete()
	{
		return isComplete;
	}
	
	public void setComplete(boolean complete)
	{
		this.isComplete=complete;
	}
	
	@Override
    public String toString() {
        String status = isComplete ? "[✓]" : "[ ]";
        return status + " " + title;
    }
}

class ToDoListApp
{
	private ArrayList<Task> tasks;
	private Scanner sc;
	
	public ToDoListApp()
	{
		tasks=new ArrayList<>();
		sc=new Scanner(System.in);
	}
	
	public void addTask()
	{
		System.out.print("Enter Task Title:");
		String title=sc.nextLine();
		
		if(!title.trim().isEmpty())
		{
			Task newTask=new Task(title);
			tasks.add(newTask);
			System.out.println("Task Added Successfully");
		}
		else
		{
			System.out.println("Task Title Cannot Be Empty");
		}
	}
	
	public void markTaskComplete()
	{
		if(tasks.isEmpty())
		{
			System.out.println("No Tasks Available");
			return;
		}
		
		displayTasks();
		System.out.print("Enter Task Number To Mark As Complete:");
		try{
			int taskNo=Integer.parseInt(sc.nextLine());
			
			if(taskNo>=1 && taskNo<=tasks.size())
			{
				Task task=tasks.get(taskNo-1);
				task.setComplete(true);
				System.out.println("Task Marked As Complete");
			}
			else
			{
				System.out.println("Invalid Task Number");
			}
		}catch(NumberFormatException e)
		{
			System.out.println("Please Enter A Valid Number");
		}
	}
	
	public void displayTasks()
	{
		if(tasks.isEmpty())
		{
			System.out.println("No Tasks In The List");
			return;
		}
		System.out.println("\n==== TO-DO LIST ====");
		for(int i=0;i<tasks.size();i++)
		{
			System.out.println((i+1)+". "+tasks.get(i));
		}
		System.out.println("=====================\n");
	}
	
	public void showMenu()
	{
		while(true)
		{
			System.out.println("\n==== TO-DO LIST MENU ====");
			System.out.println("1. Add Task");
			System.out.println("2. Mark Task As Complete");
			System.out.println("3. View All Tasks");
			System.out.println("4. Exit");
			System.out.print("Choose An Option:");
			
			String ch=sc.nextLine();
			
			switch(ch)
			{
				case "1":
						addTask();
						break;
				case "2":
						markTaskComplete();
						break;
				case "3":
						displayTasks();
						break;
				case "4":
						System.out.println("GoodBye");
						return;
				default:
						System.out.println("Invalid Option Please Try Again");
			}
		}
	}
	
	public static void main(String[] args)
	{
		ToDoListApp app=new ToDoListApp();
		app.showMenu();
	}
}