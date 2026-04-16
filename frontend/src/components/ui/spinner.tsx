export function Spinner({ size = "default" }: { size?: "sm" | "default" | "lg" }) {
  const sizeClasses = {
    sm: "h-4 w-4",
    default: "h-6 w-6",
    lg: "h-8 w-8",
  }
  
  return (
    <div className={`animate-spin rounded-full border-2 border-gray-600 border-t-blue-600 ${sizeClasses[size]}`} />
  )
}

export function LoadingScreen() {
  return (
    <div className="min-h-screen bg-gray-900 flex items-center justify-center">
      <div className="flex flex-col items-center gap-4">
        <Spinner size="lg" />
        <p className="text-gray-400">Loading...</p>
      </div>
    </div>
  )
}
