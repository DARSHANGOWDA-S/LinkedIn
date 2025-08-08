package com.goggle.linkedin.ResponseStructure;



public class ResponseStructure {
	
	
	
	private int status;
	private String message;
	private Object body;
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Object getBody() {
		return body;
	}
	public void setBody(Object body) {
		this.body = body;
	}
	/**
	 * 
	 */
	public ResponseStructure() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param status
	 * @param message
	 * @param body
	 */
	public ResponseStructure(int status, String message, Object body) {
		super();
		this.status = status;
		this.message = message;
		this.body = body;
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	@Override
	public String toString() {
		return "ResponseStructure [status=" + status + ", message=" + message + ", body=" + body + "]";
	}

}
