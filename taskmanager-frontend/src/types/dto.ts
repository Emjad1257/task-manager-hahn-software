// ================== AUTH ==================
export type LoginRequest = {
  email: string;
  password: string;
};

export type LoginResponse = {
  token: string;
};

// ================== PROJECT ==================
export type ProjectDto = {
  id: string;            // ✅ STRING (MongoDB)
  title: string;
  description?: string;
};

// ================== TASK ==================
export type TaskStatus = "TODO" | "IN_PROGRESS" | "DONE";

export type TaskDto = {
  id: string;            // ✅ STRING
  title: string;
  description?: string;
  dueDate?: string;
  status: TaskStatus;
  projectId: string;     // ✅ STRING
  projectTitle: string;
};

export type UpdateTaskDto = {
  title: string;
  description?: string;
  dueDate?: string;
  status: TaskStatus;
};

// ================== PROGRESS ==================
export type ProjectProgressDto = {
  totalTasks: number;
  completedTasks: number;
  progressPercentage: number;
};
